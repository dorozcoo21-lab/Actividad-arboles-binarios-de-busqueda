class Nodo {
    int clave;
    Nodo izquierda, derecha;

    public Nodo(int item) {
        clave = item;
        izquierda = derecha = null;
    }
}

class ArbolBinarioBusqueda {
    Nodo raiz;

    public ArbolBinarioBusqueda() {
        raiz = null;
    }

    void insertar(int clave) {
        raiz = insertarRec(raiz, clave);
    }

    Nodo insertarRec(Nodo raiz, int clave) {
        if (raiz == null) {
            raiz = new Nodo(clave);
            return raiz;
        }
        if (clave < raiz.clave)
            raiz.izquierda = insertarRec(raiz.izquierda, clave);
        else
            raiz.derecha = insertarRec(raiz.derecha, clave);

        return raiz;
    }
}

ArbolBinarioBusqueda arbol = new ArbolBinarioBusqueda();
int[] claves = {10, 43, 24, -10, 54, 0, 23, 82, 43};

for (int clave : claves) {
    arbol.insertar(clave);
}

--1

boolean buscar(int clave) {
    System.out.print("Recorrido para buscar " + clave + ": ");
    return buscarRec(raiz, clave);
}

boolean buscarRec(Nodo nodo, int clave) {
    if (nodo == null) {
        System.out.println("No se encontró la clave");
        return false;
    }
    System.out.print(nodo.clave + " ");
    if (clave == nodo.clave) {
        System.out.println("\nClave encontrada");
        return true;
    }
    if (clave < nodo.clave)
        return buscarRec(nodo.izquierda, clave);
    else
        return buscarRec(nodo.derecha, clave);
}

--2

int[] nuevasClaves = {-5, -3, 22, 44};
for (int clave : nuevasClaves) {
    arbol.insertar(clave);
}

--3

Nodo eliminarNodo(Nodo raiz, int clave) {
    if (raiz == null) return raiz;

    if (clave < raiz.clave)
        raiz.izquierda = eliminarNodo(raiz.izquierda, clave);
    else if (clave > raiz.clave)
        raiz.derecha = eliminarNodo(raiz.derecha, clave);
    else {
        if (raiz.izquierda == null)
            return raiz.derecha;
        else if (raiz.derecha == null)
            return raiz.izquierda;

        raiz.clave = minValor(raiz.derecha);
        raiz.derecha = eliminarNodo(raiz.derecha, raiz.clave);
    }

    return raiz;
}

int minValor(Nodo nodo) {
    int minv = nodo.clave;
    while (nodo.izquierda != null) {
        minv = nodo.izquierda.clave;
        nodo = nodo.izquierda;
    }
    return minv;
}

arbol.raiz = eliminarNodo(arbol.raiz, 10);
arbol.raiz = eliminarNodo(arbol.raiz, 54);
arbol.raiz = eliminarNodo(arbol.raiz, 82);
