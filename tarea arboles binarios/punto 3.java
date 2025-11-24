class Nodo {
    String clave;
    Nodo izquierda, derecha;

    public Nodo(String item) {
        clave = item;
        izquierda = derecha = null;
    }
}

class ArbolBinarioBusqueda {
    Nodo raiz;

    public ArbolBinarioBusqueda() {
        raiz = null;
    }

    void insertar(String clave) {
        raiz = insertarRec(raiz, clave);
    }

    Nodo insertarRec(Nodo raiz, String clave) {
        if (raiz == null) {
            raiz = new Nodo(clave);
            return raiz;
        }
        if (clave.compareTo(raiz.clave) < 0)
            raiz.izquierda = insertarRec(raiz.izquierda, clave);
        else
            raiz.derecha = insertarRec(raiz.derecha, clave);
        return raiz;
    }
}

ArbolBinarioBusqueda arbol = new ArbolBinarioBusqueda();
String[] claves = {"A", "Y", "E", "F", "G", "X", "W", "U", "Z", "R", "B"};
for (String clave : claves) {
    arbol.insertar(clave);
}

--1

String[] clavesBuscadas = {"U", "V", "W"};
for (String clave : clavesBuscadas) {
    System.out.print("Recorrido para buscar " + clave + ": ");
    if (arbol.buscar(clave)) {
        System.out.println("Clave encontrada");
    } else {
        System.out.println("No se encontró la clave");
    }
}

--2

String[] nuevasClaves = {"L", "M", "N", "O"};
for (String clave : nuevasClaves) {
    arbol.insertar(clave);
}
