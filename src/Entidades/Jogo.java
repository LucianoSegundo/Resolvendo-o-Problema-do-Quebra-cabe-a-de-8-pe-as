package Entidades;

import java.util.Arrays;

public class Jogo {
	
	private Jogo Pai;
		
	private int linha;
	private int coluna;
	
	private int[][] valor;
			
	public Jogo(Jogo Pai, int[][] valor, int linha, int coluna){
		this.Pai = Pai;
		this.valor = valor;
		this.linha = linha;
		this.coluna = coluna;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + Arrays.deepHashCode(valor);
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Jogo other = (Jogo) obj;
		return Arrays.deepEquals(valor, other.valor);
	}
	
	@Override
	public String toString() {
		String resultado = ""
				+ "_____________" +"\n"
				+ "| "+valor[0][0]+" | "+valor[0][1]+" | "+valor[0][2]+" |" +"\n"
				+ "| "+valor[1][0]+" | "+valor[1][1]+" | "+valor[1][2]+" |" +"\n"
				+ "| "+valor[2][0]+" | "+valor[2][1]+" | "+valor[2][2]+" |" +"\n"
				+ "^^^^^^^^^^^^^";
		
		
		return resultado;
		

	}

	public Jogo getPai() {
		return Pai;
	}

	public void setPai(Jogo pai) {
		Pai = pai;
	}


	public int[][] getValor() {
		return valor;
	}

	public void setValor(int[][] valor) {
		this.valor = valor;
	}

	public int getLinha() {
		return linha;
	}

	public void setLinha(int linha) {
		this.linha = linha;
	}

	public int getColuna() {
		return coluna;
	}

	public void setColuna(int coluna) {
		this.coluna = coluna;
	}
	
	
}

