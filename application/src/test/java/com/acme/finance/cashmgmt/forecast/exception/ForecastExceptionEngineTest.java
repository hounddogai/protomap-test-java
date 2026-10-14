package com.acme.finance.cashmgmt.forecast.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ForecastExceptionEngine engine = ForecastExceptionEngines.defaultForecastExceptionEngine();
        ForecastException item = ForecastExceptions.newForecastException("code-352", "label-225");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
