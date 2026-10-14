package com.acme.finance.leasing.lease.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LeaseMetricEngine engine = LeaseMetricEngines.defaultLeaseMetricEngine();
        LeaseMetric item = LeaseMetrics.newLeaseMetric("code-517", "title-382");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
