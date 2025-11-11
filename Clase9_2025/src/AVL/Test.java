package AVL;
import java.util.Comparator;
import java.util.Scanner;

import List.LinkedList;
import List.MyException;

public class Test {

	public static void main(String[] args) {
        Comparator<Integer> d = new DefaultComparator<Integer>();
        AVL<Integer> tree = new AVL<Integer>(d);

        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese valores enteros para cargar el AVL (escriba 'fin' para terminar):");
        while (true) {
        	String token = scanner.next();
        	if (token.equalsIgnoreCase("fin")) {
        		break;
        	}
        	try {
        		int value = Integer.parseInt(token);
        		tree.insert(value);
        		System.out.println("Insertado: " + value);
        	} catch (NumberFormatException ex) {
        		System.out.println("Entrada inválida, ingrese un entero o 'fin' para terminar.");
        	}
        }
        scanner.close();

        System.out.println("Contenido del AVL (in-order): " + tree.toString());

        LinkedList<Integer> listaOrdenada = tree.crearListaOrdenada();
        if (listaOrdenada.getSize() == 0) {
        	System.out.println("El árbol está vacío, no hay elementos para mostrar en la lista.");
        } else {
        	System.out.print("Lista ordenada resultante: ");
        	listaOrdenada.First();
        	while (!listaOrdenada.atEnd()) {
        		System.out.print(listaOrdenada.getCurrent() + " ");
        		try {
					listaOrdenada.advance();
				} catch (MyException e) {
					break;
				}
        	}
        	System.out.println();
        }
    }

}
 