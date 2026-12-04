import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.List;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class VIEW_ACCUEIL {

	private JFrame frame;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private List list;
	private JLabel lblNbLivre;
	private ArrayList<Livre> catalogue = new ArrayList<Livre>();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VIEW_ACCUEIL window = new VIEW_ACCUEIL();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public VIEW_ACCUEIL() {

		Livre livre1 = new Livre("Programmer en C", "CLaude Delonnay", 350);
		Livre livre2 = new Livre("Programmer en java", "CLaude Delonnay", 450);

		catalogue.add(livre1);
		catalogue.add(livre2);

		initialize();

		// Affiche les livres déjà présents dans le catalogue
		for (Livre livre : catalogue) {
			list.add(livre.getTitre() + " - " + livre.getAuteur() + " - " + livre.getPrix() + " €");
		}
		lblNbLivre.setText(String.valueOf(list.getItemCount()));
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		JLabel lblNewLabel = new JLabel("Titre");
		lblNewLabel.setBounds(22, 149, 46, 14);
		frame.getContentPane().add(lblNewLabel);

		textField = new JTextField();
		textField.setBounds(58, 177, 86, 20);
		frame.getContentPane().add(textField);
		textField.setColumns(10);

		list = new List();
		list.setBounds(22, 24, 136, 78);
		frame.getContentPane().add(list);

		textField_1 = new JTextField();
		textField_1.setBounds(58, 146, 86, 20);
		frame.getContentPane().add(textField_1);
		textField_1.setColumns(10);

		textField_2 = new JTextField();
		textField_2.setBounds(58, 209, 86, 20);
		frame.getContentPane().add(textField_2);
		textField_2.setColumns(10);

		JLabel lblNewLabel_1 = new JLabel("Auteur");
		lblNewLabel_1.setBounds(10, 180, 46, 14);
		frame.getContentPane().add(lblNewLabel_1);

		JLabel lblNewLabel_2 = new JLabel("Prix");
		lblNewLabel_2.setBounds(22, 212, 46, 14);
		frame.getContentPane().add(lblNewLabel_2);

		JLabel lblNewLabel_3 = new JLabel("Catalogue Livre");
		lblNewLabel_3.setBounds(22, 4, 122, 14);
		frame.getContentPane().add(lblNewLabel_3);

		JLabel lblNewLabel_4 = new JLabel("Ajouter un livre");
		lblNewLabel_4.setBounds(58, 124, 98, 14);
		frame.getContentPane().add(lblNewLabel_4);

		JLabel lblNewLabel_5 = new JLabel("nb livre :");
		lblNewLabel_5.setBounds(326, 34, 46, 14);
		frame.getContentPane().add(lblNewLabel_5);

		lblNbLivre = new JLabel("0");
		lblNbLivre.setBounds(378, 34, 46, 14);
		frame.getContentPane().add(lblNbLivre);

		JButton btnAjouter = new JButton("Ajouter");
		btnAjouter.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String titre = textField_1.getText().trim();
				String auteur = textField.getText().trim();
				String prixTexte = textField_2.getText().trim();

				// On n'ajoute rien si un champ est vide
				if (titre.isEmpty() || auteur.isEmpty() || prixTexte.isEmpty()) {
					return;
				}

				// Le prix doit être un nombre
				float prix;
				try {
					prix = Float.parseFloat(prixTexte.replace(',', '.'));
				} catch (NumberFormatException ex) {
					return;
				}

				Livre livre = new Livre(titre, auteur, prix);
				catalogue.add(livre);
				list.add(livre.getTitre() + " - " + livre.getAuteur() + " - " + livre.getPrix() + " €");
				lblNbLivre.setText(String.valueOf(list.getItemCount()));

				// On vide les champs pour la saisie suivante
				textField_1.setText("");
				textField.setText("");
				textField_2.setText("");
			}
		});
		btnAjouter.setBounds(58, 236, 89, 23);
		frame.getContentPane().add(btnAjouter);
	}
}
