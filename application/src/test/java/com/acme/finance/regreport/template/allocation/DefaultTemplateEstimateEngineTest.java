package com.acme.finance.regreport.template.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultTemplateEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultTemplateEstimateEngine engine = DefaultTemplateEstimateEngines.defaultDefaultTemplateEstimateEngine();
        DefaultTemplateEstimate item = DefaultTemplateEstimates.newDefaultTemplateEstimate("code-413", "name-330");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
