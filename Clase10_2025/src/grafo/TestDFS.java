package grafo;

import java.util.Scanner;

import List.LinkedList;
import List.MyException;

public class TestDFS {

	public static void main(String[] args) {
		GrafoEst<String> grafo = new GrafoEst<String>();
		grafo.inicializarGrafo();
		
		Scanner scanner = new Scanner(System.in);
		System.out.print("Ingrese la cantidad de vértices: ");
		int cantidadVertices = Integer.parseInt(scanner.nextLine());
		for (int i = 0; i < cantidadVertices; i++) {
			System.out.print("Etiqueta para el vértice " + (i + 1) + ": ");
			String etiqueta = scanner.nextLine();
			grafo.agregarVertice(etiqueta);
		}
		
		System.out.print("Ingrese la cantidad de aristas: ");
		int cantidadAristas = Integer.parseInt(scanner.nextLine());
		for (int i = 0; i < cantidadAristas; i++) {
			System.out.println("Arista #" + (i + 1));
			System.out.print("Origen: ");
			String origen = scanner.nextLine();
			System.out.print("Destino: ");
			String destino = scanner.nextLine();
			System.out.print("Peso (entero): ");
			int peso = Integer.parseInt(scanner.nextLine());
			grafo.agregarArista(origen, destino, peso);
		}
		
		System.out.print("Vértice de partida para DFS: ");
		String inicio = scanner.nextLine();
		scanner.close();
		
		try {
			LinkedList<String> recorrido = grafo.dfs(inicio);
			if (recorrido.getSize() == 0) {
				System.out.println("No hay vértices para recorrer.");
				return;
			}
			recorrido.First();
			System.out.print("Recorrido DFS: ");
			while (!recorrido.atEnd()) {
				System.out.print(recorrido.getCurrent());
				try {
					recorrido.advance();
					if (!recorrido.atEnd()) {
						System.out.print(" -> ");
					}
				} catch (MyException e) {
					break;
				}
			}
			System.out.println();
		} catch (IllegalArgumentException e) {
			System.out.println("Error: " + e.getMessage());
		}
	}
}
