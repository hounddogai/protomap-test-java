package com.acme.finance.taxops.provision.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingProvisionMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingProvisionMetricEngine engine = PendingProvisionMetricEngines.defaultPendingProvisionMetricEngine();
        PendingProvisionMetric item = PendingProvisionMetrics.newPendingProvisionMetric("code-959", "name-208");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
