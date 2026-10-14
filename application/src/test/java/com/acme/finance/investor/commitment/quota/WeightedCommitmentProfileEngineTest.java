package com.acme.finance.investor.commitment.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedCommitmentProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedCommitmentProfileEngine engine = WeightedCommitmentProfileEngines.defaultWeightedCommitmentProfileEngine();
        WeightedCommitmentProfile item = WeightedCommitmentProfiles.newWeightedCommitmentProfile("code-874", "name-241");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
