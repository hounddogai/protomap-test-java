package com.acme.finance.investor.commitment.commitmenttarget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedCommitmentTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedCommitmentTargetEngine engine = BatchedCommitmentTargetEngines.defaultBatchedCommitmentTargetEngine();
        BatchedCommitmentTarget item = BatchedCommitmentTargets.newBatchedCommitmentTarget("code-259", "title-468");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
