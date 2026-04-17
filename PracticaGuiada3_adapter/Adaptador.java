public class Adaptador implements Enchufe{

    private TomaCorrienteExtranjero tomaExtranjero;
    

    public Adaptador(TomaCorrienteExtranjero tomaExtranjero) {
        this.tomaExtranjero = tomaExtranjero;
    }


    @Override
    public void conectarEnchufe() {
        tomaExtranjero.conectarExtranjero();
    }

    
}
