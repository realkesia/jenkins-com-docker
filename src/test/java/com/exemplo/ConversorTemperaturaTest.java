package com.exemplo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ConversorTemperaturaTest {

    private final ConversorTemperatura conversor = new ConversorTemperatura();

    @Test
    void deveConverterCongelamentoFahrenheitParaCelsius() {
        assertEquals(0.0, conversor.fahrenheitParaCelsius(32.0), 0.001);
    }

    @Test
    void deveConverterEbulicaoFahrenheitParaCelsius() {
        assertEquals(100.0, conversor.fahrenheitParaCelsius(212.0), 0.001);
    }

    @Test
    void deveConverterCongelamentoCelsiusParaFahrenheit() {
        assertEquals(32.0, conversor.celsiusParaFahrenheit(0.0), 0.001);
    }

    @Test
    void deveConverterEbulicaoCelsiusParaFahrenheit() {
        assertEquals(212.0, conversor.celsiusParaFahrenheit(100.0), 0.001);
    }
}