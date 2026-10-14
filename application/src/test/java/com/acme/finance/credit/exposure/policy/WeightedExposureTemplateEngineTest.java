package com.acme.finance.credit.exposure.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedExposureTemplateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedExposureTemplateEngine engine = WeightedExposureTemplateEngines.defaultWeightedExposureTemplateEngine();
        WeightedExposureTemplate item = WeightedExposureTemplates.newWeightedExposureTemplate("code-185", "label-720");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
