package com.acme.finance.investor.commitment.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultCommitmentThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultCommitmentThresholdEngine engine = DefaultCommitmentThresholdEngines.defaultDefaultCommitmentThresholdEngine();
        DefaultCommitmentThreshold item = DefaultCommitmentThresholds.newDefaultCommitmentThreshold("code-955", "title-695");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
