public class Main {
    public static void main(String[] args) {

        TomaCorrienteExtranjero tomaExtranjero = new TomaCorrienteExtranjero();
        Enchufe local = new Adaptador(tomaExtranjero);

        local.conectarEnchufe();
    }
    
}
