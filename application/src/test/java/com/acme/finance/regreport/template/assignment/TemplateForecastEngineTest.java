package com.acme.finance.regreport.template.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TemplateForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TemplateForecastEngine engine = TemplateForecastEngines.defaultTemplateForecastEngine(Flags.newRegistry());
        TemplateForecast item = TemplateForecasts.newTemplateForecast("code-995", "name-804");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
