

class ArbolBinarioBusqueda {
    Nodo raiz;

    public ArbolBinarioBusqueda() {
        raiz = null;
    }

    
    void insertar(int valor) {
        raiz = insertarRec(raiz, valor);
    }

    Nodo insertarRec(Nodo raiz, int valor) {
        if (raiz == null) {
            raiz = new Nodo(valor);
            return raiz;
        }
        if (valor < raiz.valor)
            raiz.izquierdo = insertarRec(raiz.izquierdo, valor);
        else if (valor > raiz.valor)
            raiz.derecho = insertarRec(raiz.derecho, valor);
        return raiz;
    }

   
    void inOrden() {
        inOrdenRec(raiz);
    }

    void inOrdenRec(Nodo raiz) {
        if (raiz != null) {
            inOrdenRec(raiz.izquierdo);
            System.out.print(raiz.valor + " ");
            inOrdenRec(raiz.derecho);
        }
    }

    void preOrden() {
        preOrdenRec(raiz);
    }

    void preOrdenRec(Nodo raiz) {
        if (raiz != null) {
            System.out.print(raiz.valor + " ");
            preOrdenRec(raiz.izquierdo);
            preOrdenRec(raiz.derecho);
        }
    }

  
    void postOrden() {
        postOrdenRec(raiz);
    }

    void postOrdenRec(Nodo raiz) {
        if (raiz != null) {
            postOrdenRec(raiz.izquierdo);
            postOrdenRec(raiz.derecho);
            System.out.print(raiz.valor + " ");
        }
    }
}


public class Main {
    public static void main(String[] args) {
        ArbolBinarioBusqueda abb = new ArbolBinarioBusqueda();

      
        abb.insertar(50);
        abb.insertar(30);
        abb.insertar(20);
        abb.insertar(40);
        abb.insertar(70);
        abb.insertar(60);
        abb.insertar(80);

        System.out.println("Recorrido en orden:");
        abb.inOrden(); 

        System.out.println("\nRecorrido preOrden:");
        abb.preOrden(); 

        System.out.println("\nRecorrido postOrden:");
        abb.postOrden(); 
    }
}
