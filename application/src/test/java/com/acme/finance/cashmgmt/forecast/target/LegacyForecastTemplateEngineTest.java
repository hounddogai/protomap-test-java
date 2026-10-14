package com.acme.finance.cashmgmt.forecast.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyForecastTemplateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyForecastTemplateEngine engine = LegacyForecastTemplateEngines.defaultLegacyForecastTemplateEngine();
        LegacyForecastTemplate item = LegacyForecastTemplates.newLegacyForecastTemplate("code-393", "label-335");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
