package view;

import controller.pingController;

public class Main {

	public static void main(String[] args) {
		pingController cont = new pingController();
		String os = cont.so();
		if (os.contains("Linux")) {
			cont.ping("google", 1);
			cont.ping("uol", 2);
			cont.ping("terra", 3);
			{
			}

		}else {
			System.out.println("Sistema não suportado. aplicacao exclusiva do Linux");
		}
	}
}
