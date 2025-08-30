package controller;

import java.io.IOException;

import java.io.InputStreamReader;
import java.io.BufferedReader;
public class pingController {
	public String so() {
		String os = System.getProperty("os.name");

		return os;
	}

	public void ping(String nome, int comand) {
		String comando = null ;
		String linha;
		String[] linhaLida;
		switch(comand){
			case 1: comando = ("ping -4 -c 10 www.google.com.br");
					break;
			case 2: comando = ("ping -4 -c 10 www.uol.com.br");
			break;
			case 3: comando = ("ping -4 -c 10 www.terra.com.br");
			break;
			default:
				
		}
		String[] coman = comando.split(" ");
		 
		
		try {
			Process proc = Runtime.getRuntime().exec(coman);
			BufferedReader ler = new BufferedReader(new InputStreamReader(proc.getInputStream()));
			while((linha = ler.readLine())!= null) {
			if(linha.contains("avg")) {
				linhaLida = linha.split("/");
				System.out.println(nome+ ": tempoMedio --> "+linhaLida[5]+ "ms");
			}
			}
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
