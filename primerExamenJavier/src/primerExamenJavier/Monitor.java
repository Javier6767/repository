package primerExamenJavier;

public class Monitor {
	private boolean funciona;
	private final int pulgadas;
	
	public Monitor(int pulgadas) {
		funciona=true;
		this.pulgadas=pulgadas;
	
	
	}

	public boolean getFunciona() {
		return funciona;
	}
	public int getPulgadas() {
		return pulgadas;
	}
	public void setFunciona(boolean funciona) {
		this.funciona=funciona;
		
	}

}
