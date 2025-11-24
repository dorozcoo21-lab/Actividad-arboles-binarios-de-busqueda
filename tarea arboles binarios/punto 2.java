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
int[] claves = {32, 67, 43, 25, 52, 56, 78, 64, 23, 67};

for (int clave : claves) {
    arbol.insertar(clave);
}

--1

int[] clavesBuscadas = {23, 24, 25};
for (int clave : clavesBuscadas) {
    System.out.print("Recorrido para buscar " + clave + ": ");
    if (arbol.buscar(clave)) {
        System.out.println("Clave encontrada");
    } else {
        System.out.println("No se encontró la clave");
    }
}


--2

int[] nuevasClaves = {24, 26, 27};
for (int clave : nuevasClaves) {
    arbol.insertar(clave);
}
