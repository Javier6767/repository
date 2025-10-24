package primerExamenJavier;

public class Informatico {
	private Equipo unEquipo;
	
	public Informatico() {
		System.out.println("Se crea un informatico");
		unEquipo=new Equipo();
	}
	public void arreglar(Equipo unEquipo) {
		unEquipo.arreglar(unMonitor);
		unEquipo.arreglar(unTeclado);
		
	}
	public void sustituir(Monitor unMonitor,Teclado unTeclado) {
		unMonitor= new Monitor();
		unTeclado= new Teclado();
	}
		
	
}
