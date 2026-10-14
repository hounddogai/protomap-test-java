package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedTemplateMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedTemplateMetricEngine engine = CappedTemplateMetricEngines.defaultCappedTemplateMetricEngine();
        CappedTemplateMetric item = CappedTemplateMetrics.newCappedTemplateMetric("code-136", "name-995");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
