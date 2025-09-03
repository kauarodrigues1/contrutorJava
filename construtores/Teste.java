package construtores;

public class Teste {
	
	
	public static void main(String[] args) {
		Carro carro = new Carro();
		carro.ano = 2025;
		carro.marca = "Honda";
		carro.modelo = "HRV";
		
		carro.acelerar();
		System.out.println(carro.retornarAno());
		
		Carro carro2 = new Carro("Honda", "Civic", 2025);
		carro2.acelerar();
		System.out.println(carro2.retornarAno());

	}

}
