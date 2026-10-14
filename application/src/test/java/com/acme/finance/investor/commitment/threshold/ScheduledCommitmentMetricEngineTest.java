package com.acme.finance.investor.commitment.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledCommitmentMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledCommitmentMetricEngine engine = ScheduledCommitmentMetricEngines.defaultScheduledCommitmentMetricEngine();
        ScheduledCommitmentMetric item = ScheduledCommitmentMetrics.newScheduledCommitmentMetric("code-136", "title-253");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
