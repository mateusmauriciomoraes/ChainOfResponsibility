public class SuporteDesenvolvedor extends Suporte {

    public SuporteDesenvolvedor(Suporte superior) {
        listaProblemas.add(TipoProblemaComplexo.getTipoProblemaComplexo());
        setSuporteSuperior(superior);
    }

    public String getDescricaoNivel() {
        return "Desenvolvedor";
    }
}
