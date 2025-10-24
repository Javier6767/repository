package primerExamenJavier;

public class Teclado {
		private boolean funciona;
		private final boolean inalambrico;
		
		public Teclado(boolean funciona, boolean inalambrico) {
			this.funciona=funciona;
			this.inalambrico=inalambrico;
	
			
		}

		public boolean getFunciona() {
			return funciona;
		}
		public boolean getInalambrico() {
			return inalambrico;
		}
		public void setFunciona(boolean funciona) {
			this.funciona=funciona;
		
		}
		
}