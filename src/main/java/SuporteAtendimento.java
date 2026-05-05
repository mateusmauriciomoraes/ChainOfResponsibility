public class SuporteAtendimento extends Suporte {

    public SuporteAtendimento(Suporte superior) {
        listaProblemas.add(TipoProblemaMedio.getTipoProblemaMedio());
        setSuporteSuperior(superior);
    }

    public String getDescricaoNivel() {
        return "Atendimento";
    }
}
