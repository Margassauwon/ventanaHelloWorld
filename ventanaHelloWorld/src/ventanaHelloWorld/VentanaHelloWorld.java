package ventanaHelloWorld;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JTextField;
import java.awt.Color;
import java.awt.Font;

public class VentanaHelloWorld {

	private JFrame frmMiVentana;
	private JTextField textFieldNumero;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaHelloWorld window = new VentanaHelloWorld();
					window.frmMiVentana.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public VentanaHelloWorld() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmMiVentana = new JFrame();
		frmMiVentana.setFont(new Font("Courier 10 Pitch", Font.BOLD, 13));
		frmMiVentana.getContentPane().setBackground(Color.GREEN);
		frmMiVentana.setTitle("Hola Mundo");
		frmMiVentana.setBounds(100, 100, 450, 300);
		frmMiVentana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmMiVentana.getContentPane().setLayout(null);
		
		JLabel lblHolaMundo = new JLabel("");
		lblHolaMundo.setBounds(163, 88, 79, 37);
		frmMiVentana.getContentPane().add(lblHolaMundo);
		
		JButton btnCerrar = new JButton("Incrementar");
		btnCerrar.setFont(new Font("Courier 10 Pitch", Font.BOLD, 13));
		btnCerrar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				String numeroEntrada, numeroSalida;
				int numero;
				
				numeroEntrada=textFieldNumero.getText();
				numero=Integer.parseInt(numeroEntrada);
				numero++;
				numeroSalida=String.valueOf(numero);
				lblHolaMundo.setText(numeroSalida);
			}
		});
		btnCerrar.setBounds(151, 167, 105, 27);
		frmMiVentana.getContentPane().add(btnCerrar);
		
		textFieldNumero = new JTextField();
		textFieldNumero.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				frmMiVentana.getContentPane().setBackground(Color.RED);
				btnCerrar.setEnabled(false);
				
			}
			@Override
			public void mouseExited(MouseEvent e) {
				frmMiVentana.getContentPane().setBackground(Color.BLUE);
				btnCerrar.setEnabled(true);
			}
		});
		textFieldNumero.setEditable(true);
		textFieldNumero.setText("0");
		textFieldNumero.setBounds(142, 35, 114, 21);
		frmMiVentana.getContentPane().add(textFieldNumero);
		textFieldNumero.setColumns(10);
	}
}
