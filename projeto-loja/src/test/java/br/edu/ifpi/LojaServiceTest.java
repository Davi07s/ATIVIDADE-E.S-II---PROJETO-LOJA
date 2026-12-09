
package br.edu.ifpi;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class LojaServiceTest {

    private final LojaService loja = new LojaService();

    // QUESTÃO 01 - DESCONTO

    @ParameterizedTest
    @CsvSource({
            "50.00, 0.00",
            "99.99, 0.00",
            "100.00, 5.00",
            "100.01, 5.0005",
            "150.00, 7.50",
            "199.99, 9.9995",
            "200.00, 20.00",
            "200.01, 20.001",
            "250.00, 25.00"
    })
    void testarDesconto(double valor, double esperado) {
        // Arrange
        // Act
        double resultado = loja.calcularDesconto(valor);

        // Assert
        assertEquals(esperado, resultado, 0.0001);
    }

    // QUESTÃO 02 - FRETE

    @ParameterizedTest
    @CsvSource({
            "100.00, false, 20.00",
            "100.00, true, 10.00",
            "299.99, false, 20.00",
            "299.99, true, 10.00",
            "300.00, false, 0.00",
            "300.00, true, 0.00",
            "300.01, false, 0.00",
            "300.01, true, 0.00"
    })
    void testarFrete(
            double valor,
            boolean premium,
            double esperado) {

        // Arrange
        // Act
        double resultado = loja.calcularFrete(valor, premium);

        // Assert
        assertEquals(esperado, resultado, 0.0001);
    }

    // QUESTÃO 03 - CUPOM

    @ParameterizedTest
    @CsvSource({
            "PROMO10, 100.00, false, true",
            "INVALIDO, 100.00, false, false",
            "PROMO10, 99.99, false, false",
            "PROMO10, 100.00, true, false",
            "promo10, 100.00, false, false",
            "PROMO10, 150.00, false, true"
    })
    void testarValidarCupom(
            String codigo,
            double valor,
            boolean expirado,
            boolean esperado) {

        // Arrange
        // Act
        boolean resultado =
                loja.validarCupom(codigo, valor, expirado);

        // Assert
        assertEquals(esperado, resultado);
    }

    // QUESTÃO 04 - AUTORIZAÇÃO

    @ParameterizedTest
    @CsvSource({
            "true, true, true, true",
            "true, true, false, false",
            "true, false, true, false",
            "true, false, false, false",
            "false, true, true, false",
            "false, true, false, false",
            "false, false, true, false",
            "false, false, false, false"
    })
    void testarAutorizarCompra(
            boolean autenticado,
            boolean estoque,
            boolean pagamento,
            boolean esperado) {

        // Arrange
        // Act
        boolean resultado = loja.autorizarCompra(
                autenticado,
                estoque,
                pagamento
        );

        // Assert
        assertEquals(esperado, resultado);
    }
}
