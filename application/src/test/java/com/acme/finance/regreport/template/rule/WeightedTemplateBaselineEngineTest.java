package com.acme.finance.regreport.template.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedTemplateBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedTemplateBaselineEngine engine = WeightedTemplateBaselineEngines.defaultWeightedTemplateBaselineEngine();
        WeightedTemplateBaseline item = WeightedTemplateBaselines.newWeightedTemplateBaseline("code-149", "label-277");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
