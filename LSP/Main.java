package LSP;

public class Main {
    
    
    public static void printTipo(Ave ave){
        System.out.println(ave.getClass().toString());
    }

    public static void main(String[] args) {
        Ave andorinha = new Andorinha();
        Pinguim pinguim = new Pinguim();

        printTipo(andorinha);
        printTipo(pinguim);
    }
}

