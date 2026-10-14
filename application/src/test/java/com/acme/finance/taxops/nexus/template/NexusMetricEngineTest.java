package com.acme.finance.taxops.nexus.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        NexusMetricEngine engine = NexusMetricEngines.defaultNexusMetricEngine();
        NexusMetric item = NexusMetrics.newNexusMetric("code-406", "label-777");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
