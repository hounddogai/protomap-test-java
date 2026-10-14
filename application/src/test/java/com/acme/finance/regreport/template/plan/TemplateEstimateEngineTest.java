package com.acme.finance.regreport.template.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TemplateEstimateEngine engine = TemplateEstimateEngines.defaultTemplateEstimateEngine();
        TemplateEstimate item = TemplateEstimates.newTemplateEstimate("code-738", "label-966");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
