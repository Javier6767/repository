package primerExamenJavier;

public class Equipo {
	private Monitor unMonitor;
	private Teclado unTeclado;
	
	public Equipo(Teclado unTeclado, Monitor unMonitor) {
	this.unMonitor=unMonitor;
	this.unTeclado=unTeclado;
	}
	public Equipo(boolean inalambrico, int pulgadas) {
		unTeclado=new Teclado(inalambrico);
		unMonitor=new Monitor(pulgadas);
	}
	public void arreglar() {
		unTeclado.set
	}
}
	
