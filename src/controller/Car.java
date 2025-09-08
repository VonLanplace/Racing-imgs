package controller;

import java.util.concurrent.Semaphore;

import javax.swing.JLabel;

import view.MainMenu;

public class Car extends Thread {
	private static int distTot = 410;
	private static int veloMax = 10;
	private JLabel imagem;
	private static int pos = 0;
	private MainMenu mainMenu;
	private Semaphore mutex;

	public Car(JLabel car, MainMenu mainMenu, Semaphore mutex) {
		this.imagem = car;
		this.mainMenu = mainMenu;
		this.mutex = mutex;
	}

	@Override
	public void run() {
		try {
			go();
		} catch (InterruptedException e) {
			mainMenu.showErr(e.getMessage());
		} finally {
		}
	}

	private void go() throws InterruptedException {
		int dist = 10;
		dist += (int) (Math.random() * (veloMax + 1));

		while (dist < Car.distTot) {
			imagem.setLocation(dist, imagem.getY());
			try {
				mutex.acquire();
				if (pos > 0) {
					mainMenu.getTxtPerdedor().setText(this.imagem.getToolTipText());
				}
				mainMenu.repaintMenu();
			} catch (Exception e) {
				throw e;
			} finally {
				mutex.release();
			}
			sleep(100);
			dist += (int) (Math.random() * (veloMax + 1));
		}

		pos++;
		if (pos == 1) {
			mainMenu.getTxtVencedor().setText(this.imagem.getToolTipText());
		} else if (pos >= mainMenu.getCarNum() - 1) {
			mainMenu.getBtnClose().setVisible(true);
		}

		try {
			mutex.acquire();
			mainMenu.repaintMenu();
		} catch (Exception e) {
			throw e;
		} finally {
			mutex.release();
		}
	}
}
