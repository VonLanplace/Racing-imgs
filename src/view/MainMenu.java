package view;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import java.util.concurrent.Semaphore;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import controller.Car;

public class MainMenu extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtVencedor;
	private JTextField txtPerdedor;
	private int carNum = 2;
	private Semaphore mutex = new Semaphore(1);
	private JLabel lblPerdedor = new JLabel("Perdedor");
	private JLabel lblVencedor = new JLabel("Vencedor");
	private JButton btnCorrer = new JButton("Correr");
	private JButton btnClose = new JButton("Close");
	private JLabel lblCarro_2 = new JLabel("");
	private JLabel lblCarro_1 = new JLabel("");

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MainMenu frame = new MainMenu();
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
	public MainMenu() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 500, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		lblCarro_1.setToolTipText("Knuckles");

		lblCarro_1.setForeground(new Color(165, 29, 45));
		lblCarro_1.setHorizontalAlignment(SwingConstants.LEFT);
		lblCarro_1.setFont(new Font("Dialog", Font.BOLD | Font.ITALIC, 5));
		lblCarro_1.setBounds(10, 0, 100, 100);
		lblCarro_1.setIcon(imagemSet("Knuckles.png"));
		contentPane.add(lblCarro_1);
		lblCarro_2.setToolTipText("Sonic");

		lblCarro_2.setForeground(new Color(26, 95, 180));
		lblCarro_2.setHorizontalAlignment(SwingConstants.LEFT);
		lblCarro_2.setFont(new Font("Dialog", Font.BOLD | Font.ITALIC, 5));
		lblCarro_2.setBounds(10, 98, 100, 100);
		lblCarro_2.setIcon(imagemSet("Sonic.png"));
		contentPane.add(lblCarro_2);

		MainMenu mainMenu = this;
		btnCorrer.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtPerdedor.setText("Perdedor");
				txtVencedor.setText("Vencedor");
				btnCorrer.setVisible(false);
				Car car = new Car(lblCarro_1, mainMenu, mutex);
				car.start();
				Car car2 = new Car(lblCarro_2, mainMenu, mutex);
				car2.start();
			}
		});
		btnCorrer.setBounds(10, 232, 106, 27);
		contentPane.add(btnCorrer);

		btnClose.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mainMenu.dispose();
			}
		});
		btnClose.setBounds(10, 193, 106, 27);
		btnClose.setVisible(false);
		contentPane.add(btnClose);

		lblVencedor.setBounds(297, 215, 60, 17);
		contentPane.add(lblVencedor);

		txtVencedor = new JTextField();
		txtVencedor.setBounds(362, 213, 114, 21);
		txtVencedor.setColumns(10);
		contentPane.add(txtVencedor);

		lblPerdedor.setBounds(297, 240, 60, 17);
		contentPane.add(lblPerdedor);

		txtPerdedor = new JTextField();
		txtPerdedor.setColumns(10);
		txtPerdedor.setBounds(362, 238, 114, 21);
		contentPane.add(txtPerdedor);

		JSeparator separator = new JSeparator();
		separator.setBounds(18, 98, 458, 2);
		contentPane.add(separator);

		validate();
	}

	public void repaintMenu() {
		this.revalidate();
		this.repaint();
	}

	public ImageIcon imagemSet(String name) {
		StringBuilder url = new StringBuilder("/images/");
		url.append(name);
		URL imageUrl = getClass().getResource(url.toString());
		if (imageUrl != null) {
			ImageIcon icon = new ImageIcon(imageUrl);
			validate();
			return icon;
		} else {
			System.err.println("Imagem não encontrada: " + url.toString());
			return null;
		}
	}

	public void showErr(String e) {
		String[] e1 = e.split(":");
		JOptionPane.showMessageDialog(this, e1[0] + ":", e1[1], JOptionPane.ERROR_MESSAGE);
	}

	public JTextField getTxtPerdedor() {
		return txtPerdedor;
	}

	public JTextField getTxtVencedor() {
		return txtVencedor;
	}

	public void setTxtVencedor(JTextField txtVencedor) {
		this.txtVencedor = txtVencedor;
	}

	public void setTxtPerdedor(JTextField txtPerdedor) {
		this.txtPerdedor = txtPerdedor;
	}

	public int getCarNum() {
		return carNum;
	}

	public void setCarNum(int carNum) {
		this.carNum = carNum;
	}

	public JButton getBtnCorrer() {
		return btnCorrer;
	}

	public void setBtnCorrer(JButton btnCorrer) {
		this.btnCorrer = btnCorrer;
	}

	public JButton getBtnClose() {
		return btnClose;
	}

	public void setBtnClose(JButton btnClose) {
		this.btnClose = btnClose;
	}
}
