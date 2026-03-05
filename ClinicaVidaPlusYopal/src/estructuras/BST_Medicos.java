package estructuras;

import modelo.Medico;

/**
 * BST_Medicos
 * Implementación de un Árbol Binario de Búsqueda para almacenar médicos.
 */
public class BST_Medicos {

    private NodoMedico raiz;

    /**
     * Método público para insertar médicos
     */
    public void insertar(Medico m) {
        raiz = insertarRec(raiz, m);
    }

    /**
     * Inserción recursiva
     */
    private NodoMedico insertarRec(NodoMedico nodo, Medico m) {

        if (nodo == null) {
            return new NodoMedico(m);
        }

        if (m.codigo < nodo.dato.codigo) {
            nodo.izq = insertarRec(nodo.izq, m);
        } else if (m.codigo > nodo.dato.codigo) {
            nodo.der = insertarRec(nodo.der, m);
        }

        return nodo;
    }

    /**
     * Buscar médico por código
     */
    public Medico buscar(int codigo) {
        return buscarRec(raiz, codigo);
    }

    private Medico buscarRec(NodoMedico nodo, int codigo) {

        if (nodo == null)
            return null;

        if (codigo == nodo.dato.codigo)
            return nodo.dato;

        if (codigo < nodo.dato.codigo)
            return buscarRec(nodo.izq, codigo);

        return buscarRec(nodo.der, codigo);
    }

    /**
     * Recorrido INORDEN
     * (izquierda - raíz - derecha)
     */
    public void inOrden() {
        inOrdenRec(raiz);
    }

    private void inOrdenRec(NodoMedico nodo) {

        if (nodo != null) {

            inOrdenRec(nodo.izq);

            System.out.println(nodo.dato);

            inOrdenRec(nodo.der);
        }
    }

    /**
     * Recorrido PREORDEN
     */
    public void preOrden() {
        preOrdenRec(raiz);
    }

    private void preOrdenRec(NodoMedico nodo) {

        if (nodo != null) {

            System.out.println(nodo.dato);

            preOrdenRec(nodo.izq);

            preOrdenRec(nodo.der);
        }
    }

    /**
     * Recorrido POSTORDEN
     */
    public void postOrden() {
        postOrdenRec(raiz);
    }

    private void postOrdenRec(NodoMedico nodo) {

        if (nodo != null) {

            postOrdenRec(nodo.izq);

            postOrdenRec(nodo.der);

            System.out.println(nodo.dato);
        }
    }

    /**
     * Calcular altura del árbol
     */
    public int altura() {
        return alturaRec(raiz);
    }

    private int alturaRec(NodoMedico nodo) {

        if (nodo == null)
            return -1;

        int izq = alturaRec(nodo.izq);
        int der = alturaRec(nodo.der);

        return 1 + Math.max(izq, der);
    }

    /*
     ANÁLISIS DE COMPLEJIDAD

     En un árbol balanceado:

     insertar() = O(log n)
     buscar() = O(log n)

     En el peor caso (árbol degenerado):

     insertar() = O(n)
     buscar() = O(n)

     Esto ocurre si los códigos se insertan en orden ascendente,
     porque el árbol deja de ser balanceado y se convierte en
     una estructura similar a una lista enlazada.
     */
}