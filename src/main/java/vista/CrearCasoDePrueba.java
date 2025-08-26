package vista;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class CrearCasoDePrueba extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;
	private JTextField textField_4;
	private JTextField textField_5;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CrearCasoDePrueba frame = new CrearCasoDePrueba();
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
	public CrearCasoDePrueba() {
		setTitle("Nuevo Caso de Prueba");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 737, 796);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Detalle");
		lblNewLabel.setFont(new Font("Unispace", Font.PLAIN, 18));
		lblNewLabel.setBounds(24, 166, 181, 26);
		contentPane.add(lblNewLabel);
		
		textField = new JTextField();
		textField.setFont(new Font("Unispace", Font.PLAIN, 14));
		textField.setBounds(177, 169, 477, 46);
		contentPane.add(textField);
		textField.setColumns(10);
		
		JLabel lblProyecto = new JLabel("Proyecto");
		lblProyecto.setFont(new Font("Unispace", Font.PLAIN, 18));
		lblProyecto.setBounds(24, 31, 181, 26);
		contentPane.add(lblProyecto);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setFont(new Font("Unispace", Font.PLAIN, 14));
		comboBox.setBounds(227, 31, 271, 27);
		contentPane.add(comboBox);
		
		JLabel lblEscenario = new JLabel("Escenario");
		lblEscenario.setFont(new Font("Unispace", Font.PLAIN, 18));
		lblEscenario.setBounds(24, 68, 181, 26);
		contentPane.add(lblEscenario);
		
		JComboBox comboBox_1 = new JComboBox();
		comboBox_1.setFont(new Font("Unispace", Font.PLAIN, 14));
		comboBox_1.setBounds(227, 68, 271, 27);
		contentPane.add(comboBox_1);
		
		JLabel lblGiven = new JLabel("Given");
		lblGiven.setFont(new Font("Unispace", Font.PLAIN, 18));
		lblGiven.setBounds(24, 295, 181, 26);
		contentPane.add(lblGiven);
		
		textField_1 = new JTextField();
		textField_1.setFont(new Font("Unispace", Font.PLAIN, 14));
		textField_1.setColumns(10);
		textField_1.setBounds(177, 298, 477, 44);
		contentPane.add(textField_1);
		
		JLabel lblWhen = new JLabel("When");
		lblWhen.setFont(new Font("Unispace", Font.PLAIN, 18));
		lblWhen.setBounds(24, 378, 181, 26);
		contentPane.add(lblWhen);
		
		textField_2 = new JTextField();
		textField_2.setFont(new Font("Unispace", Font.PLAIN, 14));
		textField_2.setColumns(10);
		textField_2.setBounds(177, 381, 477, 44);
		contentPane.add(textField_2);
		
		JLabel lblThen = new JLabel("Then");
		lblThen.setFont(new Font("Unispace", Font.PLAIN, 18));
		lblThen.setBounds(24, 461, 181, 26);
		contentPane.add(lblThen);
		
		textField_3 = new JTextField();
		textField_3.setFont(new Font("Unispace", Font.PLAIN, 14));
		textField_3.setColumns(10);
		textField_3.setBounds(177, 464, 477, 51);
		contentPane.add(textField_3);
		
		JLabel lblEstado = new JLabel("Estado");
		lblEstado.setFont(new Font("Unispace", Font.PLAIN, 18));
		lblEstado.setBounds(368, 226, 181, 26);
		contentPane.add(lblEstado);
		
		JComboBox comboBox_2 = new JComboBox();
		comboBox_2.setFont(new Font("Unispace", Font.PLAIN, 14));
		comboBox_2.setModel(new DefaultComboBoxModel(new String[] {"listo", "bloqueado", "in progress", "finalizado"}));
		comboBox_2.setBounds(521, 231, 133, 22);
		contentPane.add(comboBox_2);
		
		JLabel lblNombre = new JLabel("Nombre");
		lblNombre.setFont(new Font("Unispace", Font.PLAIN, 18));
		lblNombre.setBounds(24, 129, 181, 26);
		contentPane.add(lblNombre);
		
		textField_4 = new JTextField();
		textField_4.setFont(new Font("Unispace", Font.PLAIN, 14));
		textField_4.setColumns(10);
		textField_4.setBounds(177, 132, 477, 26);
		contentPane.add(textField_4);
		
		JLabel lblCriterioDeAceptacin = new JLabel("Criterio de Aceptación");
		lblCriterioDeAceptacin.setFont(new Font("Unispace", Font.PLAIN, 18));
		lblCriterioDeAceptacin.setBounds(24, 543, 314, 26);
		contentPane.add(lblCriterioDeAceptacin);
		
		textField_5 = new JTextField();
		textField_5.setFont(new Font("Unispace", Font.PLAIN, 14));
		textField_5.setColumns(10);
		textField_5.setBounds(64, 587, 590, 73);
		contentPane.add(textField_5);
		
		JButton btnNewButton = new JButton("CREAR");
		btnNewButton.setBackground(Color.GREEN);
		btnNewButton.setForeground(Color.BLACK);
		btnNewButton.setFont(new Font("Unispace", Font.PLAIN, 18));
		btnNewButton.setBounds(521, 683, 133, 51);
		contentPane.add(btnNewButton);
		
		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				CrearCasoDePrueba.this.dispose(); 
			}
		});
		btnCancelar.setFont(new Font("Unispace", Font.PLAIN, 15));
		btnCancelar.setBounds(64, 701, 133, 33);
		contentPane.add(btnCancelar);

	}

}
