package construtores;

public class Carro {
	
	String marca;
	String modelo;
	int ano;
	
	public Carro() {
		
	}
	
	public Carro(String marca, String modelo, int ano) {
		this.marca = marca;
		this.modelo = modelo;
		this.ano = ano;
	}
	
	public void acelerar() {
		System.out.println("Carroda marca " + this.marca + " e modelo " + this.modelo + " acelerando");
	}
	public int retornarAno() {
		return ano;
	}

}
