import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.util.ArrayList;

import javax.swing.JTextField;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JList;

public class GUIArray extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private ArrayList<String> listaAlumnos = new ArrayList<>();
	private DefaultListModel<String> listModel;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					GUIArray frame = new GUIArray();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public GUIArray() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 588, 557);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Alumnos");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel.setBounds(220, 11, 180, 46);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Nombre:");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_1.setBounds(64, 110, 108, 24);
		contentPane.add(lblNewLabel_1);
		
		textField = new JTextField();
		textField.setBounds(161, 92, 239, 67);
		contentPane.add(textField);
		textField.setColumns(10);
		
		JButton btnNewButton = new JButton("Agregar");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 String nombre = textField.getText();
			        listaAlumnos.add(nombre);
			        listModel.addElement(nombre); 
			        textField.setText(""); 
			}
		});
		btnNewButton.setBounds(76, 205, 147, 57);
		contentPane.add(btnNewButton);
		
		JButton btnBuscar = new JButton("Buscar");
		btnBuscar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String nombreBuscado = textField.getText();
		        if(listaAlumnos.contains(nombreBuscado)) {
		        	JOptionPane.showMessageDialog(null, "El alumno " + nombreBuscado + " se encuentra en la lista.");
		        }else {
		        	JOptionPane.showMessageDialog(null, "El alumno " + nombreBuscado + " no se encuentra en la lista.");
		        }
			}
		});
		btnBuscar.setBounds(298, 205, 147, 57);
		contentPane.add(btnBuscar);
		
		listModel = new DefaultListModel<>();
		JList list = new JList(listModel);
		list.setBounds(189, 328, 211, 181);
		contentPane.add(list);
		
		JLabel lblNewLabel_2 = new JLabel("Lista de alumnos:");
		lblNewLabel_2.setBounds(189, 303, 171, 14);
		contentPane.add(lblNewLabel_2);
	}
}
