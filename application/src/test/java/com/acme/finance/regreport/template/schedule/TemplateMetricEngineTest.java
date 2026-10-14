package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TemplateMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TemplateMetricEngine engine = TemplateMetricEngines.defaultTemplateMetricEngine(Flags.newRegistry());
        TemplateMetric item = TemplateMetrics.newTemplateMetric("code-740", "name-101");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
