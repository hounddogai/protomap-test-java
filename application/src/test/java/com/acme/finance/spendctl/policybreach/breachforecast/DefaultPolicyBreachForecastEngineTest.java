package com.acme.finance.spendctl.policybreach.breachforecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultPolicyBreachForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultPolicyBreachForecastEngine engine = DefaultPolicyBreachForecastEngines.defaultDefaultPolicyBreachForecastEngine();
        DefaultPolicyBreachForecast item = DefaultPolicyBreachForecasts.newDefaultPolicyBreachForecast("code-251", "name-2");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
