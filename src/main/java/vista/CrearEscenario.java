package vista;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class CrearEscenario extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField_nombre;
	private JTextField textField_desc;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CrearEscenario frame = new CrearEscenario();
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
	public CrearEscenario() {
		setTitle("Crear Nuevo Escenario");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 612, 730);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Proyecto Asignado");
		lblNewLabel.setFont(new Font("Unispace", Font.PLAIN, 18));
		lblNewLabel.setBounds(84, 99, 200, 27);
		contentPane.add(lblNewLabel);
		
		JComboBox comboBox_proyasig = new JComboBox();
		comboBox_proyasig.setBounds(94, 137, 355, 27);
		contentPane.add(comboBox_proyasig);
		
		JLabel lblNombre = new JLabel("Nombre");
		lblNombre.setFont(new Font("Unispace", Font.PLAIN, 18));
		lblNombre.setBounds(84, 222, 200, 27);
		contentPane.add(lblNombre);
		
		JLabel lblDescripcin = new JLabel("Descripción");
		lblDescripcin.setFont(new Font("Unispace", Font.PLAIN, 18));
		lblDescripcin.setBounds(84, 357, 200, 27);
		contentPane.add(lblDescripcin);
		
		textField_nombre = new JTextField();
		textField_nombre.setBounds(94, 260, 355, 27);
		contentPane.add(textField_nombre);
		textField_nombre.setColumns(10);
		
		textField_desc = new JTextField();
		textField_desc.setColumns(10);
		textField_desc.setBounds(94, 410, 355, 68);
		contentPane.add(textField_desc);
		
		JButton btnCrearEscenario = new JButton("Crear Escenario");
		btnCrearEscenario.setFont(new Font("Unispace", Font.PLAIN, 14));
		btnCrearEscenario.setBackground(Color.GREEN);
		btnCrearEscenario.setBounds(258, 584, 191, 55);
		contentPane.add(btnCrearEscenario);
		
		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.setFont(new Font("Unispace", Font.PLAIN, 14));
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				CrearEscenario.this.dispose();
			}
		});
		btnCancelar.setBounds(68, 616, 159, 23);
		contentPane.add(btnCancelar);

	}
}
