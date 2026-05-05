public class SuporteAutomatico extends Suporte {

    public SuporteAutomatico(Suporte superior) {
        listaProblemas.add(TipoProblemaSimples.getTipoProblemaSimples());
        setSuporteSuperior(superior);
    }

    public String getDescricaoNivel() {
        return "Automático";
    }
}
