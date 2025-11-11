package tree;

public interface TREETDA<E> {
	public boolean pertenece(E elemento);
	public void insertar(E elemento, E padre);
	public E eliminar(E elemento);
}
