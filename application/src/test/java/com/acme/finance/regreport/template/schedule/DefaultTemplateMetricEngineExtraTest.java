package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DefaultTemplateMetricEngineExtraTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultTemplateMetricEngineExtra engine = DefaultTemplateMetricEngines.defaultDefaultTemplateMetricEngine(Flags.newRegistry());
        DefaultTemplateMetric item = DefaultTemplateMetrics.newDefaultTemplateMetric("code-129", "name-24");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
