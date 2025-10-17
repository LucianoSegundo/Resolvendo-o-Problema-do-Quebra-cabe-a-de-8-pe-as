package ordenador;

import java.time.Duration;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

import Entidades.Jogo;

public class Main {

	public static void main(String[] args) {
		HashSet<Jogo> visitados = new HashSet<>();
		ArrayList<Jogo> lista = new ArrayList<>();
		ArrayList<Jogo> resultado = new ArrayList<>();

		int[][] objet = { { 0, 1, 2 }, { 3, 4, 5 }, { 6, 7, 8 } };

		Jogo objetivo = new Jogo(null, objet, 0, 0);

		int[][] ini = { { 7, 2, 4 }, { 5, 0, 6 }, { 8, 3, 1 } };
		Jogo inicio = new Jogo(null, ini, 1, 1);

		resolverProblema(inicio, objetivo);

	}

	public static void resolverProblema(Jogo noAtual, Jogo objetivoFinal) {
		Long interacoes = 0l;
		Long rejeitados = 0l;
		boolean achou = false;

		HashSet<Jogo> visitados = new HashSet<>();
		ArrayList<Jogo> resultado = new ArrayList<>();
		ArrayList<Jogo> lista = new ArrayList<>();

		lista.add(noAtual);

		LocalTime inicio = LocalTime.now();

		do {

			noAtual = lista.get(0);

			interacoes++; // contando quantidade de interações necessárias para chegar no resultado

			if (!visitados.contains(noAtual)) {
				visitados.add(noAtual);

				if (noAtual.equals(objetivoFinal)) {
					resultado.add(noAtual);

					achou = true;
					System.out.println("achou o resultado");

				} else {
					// criarFilhos(lista, noAtual);
					criarFilhoComPai(lista, noAtual);
					lista.remove(0);

				}

			} else {
				rejeitados++;
				lista.remove(0);
			}

		} while (!lista.isEmpty() && achou == false);

		LocalTime fim = LocalTime.now();

		if (resultado.isEmpty() == false) {

			Jogo copia = resultado.get(0);

			while (copia.getPai() != null) {

				resultado.add(0, copia);
				copia = copia.getPai();
			}

			for (Jogo jogo : resultado) {
				System.out.println(jogo.toString());
			}
			System.out.println();

			System.out
					.println("Tempo Inicio: " + inicio.getHour() + ":" + inicio.getMinute() + ":" + inicio.getSecond());
			System.out.println("Tempo de Termino: " + fim.getHour() + ":" + fim.getMinute() + ":" + fim.getSecond());
			Duration duracao = Duration.between(inicio, fim);
			System.out.println(
					"duracao: " + duracao.toHoursPart() + ":" + duracao.toMinutes() + ":" + duracao.toSecondsPart());
			System.out.println("Numero de interações: " + interacoes);
			System.out.println("Numero de reijeitados: " + rejeitados);
			System.out.println("Total de Visitados " + (interacoes - rejeitados));

		} else
			System.out.println("lista de resultados está vazia. num interacoes: " + interacoes);

	}

	public static void criarFilhos(List<Jogo> lista, Jogo no) {
		int lin = no.getLinha();
		int colu = no.getColuna();

		// criando apenas filhos em jogadas validas, em uma das direcoes ao redor da
		// casa vazia.

		if (lin + 1 >= 0 && lin + 1 < no.getValor().length) {

			int[][] novo = new int[no.getValor().length][3];
			for (int i = 0; i < no.getValor().length; i++) {
				novo[i] = no.getValor()[i].clone();
			}

			int temporario = novo[lin + 1][colu];
			novo[lin + 1][colu] = novo[lin][colu];
			novo[lin][colu] = temporario;

			if (no.getPai() == null || Arrays.deepEquals(novo, no.getPai().getValor()) == false) {

				Jogo novoJogo = new Jogo(no, novo, lin + 1, colu);
				lista.add(novoJogo);
			}
		}
		if (lin - 1 >= 0 && lin - 1 < no.getValor().length) {

			int[][] novo = new int[no.getValor().length][3];
			for (int i = 0; i < no.getValor().length; i++) {
				novo[i] = no.getValor()[i].clone();
			}

			int temporario = novo[lin - 1][colu];
			novo[lin - 1][colu] = novo[lin][colu];
			novo[lin][colu] = temporario;

			if (no.getPai() == null || Arrays.deepEquals(novo, no.getPai().getValor()) == false) {

				Jogo novoJogo = new Jogo(no, novo, lin - 1, colu);
				lista.add(novoJogo);
			}
		}
		if (colu + 1 >= 0 && colu + 1 < no.getValor()[0].length) {

			int[][] novo = new int[no.getValor().length][3];
			for (int i = 0; i < no.getValor().length; i++) {
				novo[i] = no.getValor()[i].clone();
			}

			int temporario = novo[lin][colu + 1];
			novo[lin][colu + 1] = novo[lin][colu];
			novo[lin][colu] = temporario;

			// podando o pai
			if (no.getPai() == null || Arrays.deepEquals(novo, no.getPai().getValor()) == false) {
				Jogo novoJogo = new Jogo(no, novo, lin, colu + 1);
				lista.add(novoJogo);
			}

		}
		if (colu - 1 >= 0 && colu - 1 < no.getValor()[0].length) {

			int[][] novo = new int[no.getValor().length][3];
			for (int i = 0; i < no.getValor().length; i++) {
				novo[i] = no.getValor()[i].clone();
			}

			int temporario = novo[lin][colu - 1];
			novo[lin][colu - 1] = novo[lin][colu];
			novo[lin][colu] = temporario;

			if (no.getPai() == null || Arrays.deepEquals(novo, no.getPai().getValor()) == false) {
				Jogo novoJogo = new Jogo(no, novo, lin, colu - 1);
				lista.add(novoJogo);

			}

		}
	}

	// criar filhos sem filtrar o node do pai, para fins de comparacao
	public static void criarFilhoComPai(List<Jogo> lista, Jogo no) {
		int lin = no.getLinha();
		int colu = no.getColuna();

		if (lin + 1 >= 0 && lin + 1 < no.getValor().length) {

			int[][] novo = new int[no.getValor().length][3];
			for (int i = 0; i < no.getValor().length; i++) {
				novo[i] = no.getValor()[i].clone();
			}

			int temporario = novo[lin + 1][colu];
			novo[lin + 1][colu] = novo[lin][colu];
			novo[lin][colu] = temporario;

			Jogo novoJogo = new Jogo(no, novo, lin + 1, colu);
			lista.add(novoJogo);

		}
		if (lin - 1 >= 0 && lin - 1 < no.getValor().length) {

			int[][] novo = new int[no.getValor().length][3];
			for (int i = 0; i < no.getValor().length; i++) {
				novo[i] = no.getValor()[i].clone();
			}

			int temporario = novo[lin - 1][colu];
			novo[lin - 1][colu] = novo[lin][colu];
			novo[lin][colu] = temporario;

			Jogo novoJogo = new Jogo(no, novo, lin - 1, colu);
			lista.add(novoJogo);

		}
		if (colu + 1 >= 0 && colu + 1 < no.getValor()[0].length) {

			int[][] novo = new int[no.getValor().length][3];
			for (int i = 0; i < no.getValor().length; i++) {
				novo[i] = no.getValor()[i].clone();
			}

			int temporario = novo[lin][colu + 1];
			novo[lin][colu + 1] = novo[lin][colu];
			novo[lin][colu] = temporario;

			Jogo novoJogo = new Jogo(no, novo, lin, colu + 1);
			lista.add(novoJogo);

		}
		if (colu - 1 >= 0 && colu - 1 < no.getValor()[0].length) {

			int[][] novo = new int[no.getValor().length][3];
			for (int i = 0; i < no.getValor().length; i++) {
				novo[i] = no.getValor()[i].clone();
			}

			int temporario = novo[lin][colu - 1];
			novo[lin][colu - 1] = novo[lin][colu];
			novo[lin][colu] = temporario;

			Jogo novoJogo = new Jogo(no, novo, lin, colu - 1);
			lista.add(novoJogo);

		}
	}
}
