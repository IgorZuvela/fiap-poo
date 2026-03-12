package br.com.fiapride.main;

import br.com.fiapride.model.Celular;

/*public class SistemaPrincipal{
	
	public static void main(String[] args) {
		
		Passageiro passageiro1 = new Passageiro();
		passageiro1.nome = "Ana Silva";
		passageiro1.saldo = 50.0;
		
		Passageiro passageiro2 = new Passageiro();
		passageiro2.nome = "Carlos Souza";
		passageiro2.saldo = 12.50;
		
		System.out.println("--- Sistema FiapRide ---");
		System.out.println("Passageiro: " + passageiro1.nome + " | Saldo: R$" + passageiro1.saldo);
		System.out.println("Passageiro: " + passageiro2.nome + " | Saldo: R$" + passageiro2.saldo);
	}
}*/

public class SistemaPrincipal{
	
	public static void main(String[] args) {
		
		Celular celular1 = new Celular();
		celular1.cor = "Preto";
		celular1.marca = "Samsung";
		celular1.modelo = "A55";
		
		Celular celular2 = new Celular();
		celular2.cor = "Azul";
		celular2.marca = "Apple";
		celular2.modelo = "Iphone 11";
		
		
		System.out.println("--- Sistema FiapRide Celulares ---");
		System.out.println("--- CORES ---");
		System.out.println("Celular 1: " + celular1.cor);
		System.out.println("Celular 2: " + celular2.cor);
		System.out.println("--- MARCAS ---");
		System.out.println("Celular 1: " + celular1.marca);
		System.out.println("Celular 2: " + celular2.marca);
		System.out.println("--- MODELOS ---");
		System.out.println("Celular 1: " + celular1.modelo);
		System.out.println("Celular 2: " + celular2.modelo);
	}
}