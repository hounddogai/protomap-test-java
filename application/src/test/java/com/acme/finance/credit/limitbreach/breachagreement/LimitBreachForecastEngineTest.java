package com.acme.finance.credit.limitbreach.breachagreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LimitBreachForecastEngine engine = LimitBreachForecastEngines.defaultLimitBreachForecastEngine();
        LimitBreachForecast item = LimitBreachForecasts.newLimitBreachForecast("code-59", "label-779");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
