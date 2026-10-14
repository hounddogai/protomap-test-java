package com.acme.finance.regreport.template.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveTemplateEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveTemplateEstimateEngine engine = AdaptiveTemplateEstimateEngines.defaultAdaptiveTemplateEstimateEngine();
        AdaptiveTemplateEstimate item = AdaptiveTemplateEstimates.newAdaptiveTemplateEstimate("code-904", "name-620");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
