package com.acme.finance.regreport.template.templatenotice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultTemplateAdjustmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultTemplateAdjustmentEngine engine = DefaultTemplateAdjustmentEngines.defaultDefaultTemplateAdjustmentEngine();
        DefaultTemplateAdjustment item = DefaultTemplateAdjustments.newDefaultTemplateAdjustment("code-678", "name-941");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
