public class TipoProblemaComplexo implements TipoProblema {

    private static TipoProblemaComplexo tipoProblemaComplexo = new TipoProblemaComplexo();

    private TipoProblemaComplexo() {}

    public static TipoProblemaComplexo getTipoProblemaComplexo() {
        return tipoProblemaComplexo;
    }
}
