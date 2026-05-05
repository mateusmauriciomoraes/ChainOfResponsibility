import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ProblemaTest {

    SuporteDesenvolvedor desenvolvedor;
    SuporteAtendimento atendimento;
    SuporteAutomatico automatico;

    @BeforeEach
    void setUp() {
        desenvolvedor = new SuporteDesenvolvedor(null);
        atendimento = new SuporteAtendimento(desenvolvedor);
        automatico = new SuporteAutomatico(atendimento);
    }

    @Test
    void deveRetornarAutomaticoParaProblemaSimples() {
        assertEquals("Automático", automatico.resolverProblema(new Problema(TipoProblemaSimples.getTipoProblemaSimples())));
    }

    @Test
    void deveRetornarAtendimentoParaProblemaMedio() {
        assertEquals("Atendimento", automatico.resolverProblema(new Problema(TipoProblemaMedio.getTipoProblemaMedio())));
    }

    @Test
    void deveRetornarDesenvolvedorParaProblemaComplexo() {
        assertEquals("Desenvolvedor", automatico.resolverProblema(new Problema(TipoProblemaComplexo.getTipoProblemaComplexo())));
    }
}
