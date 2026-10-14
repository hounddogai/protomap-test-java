package com.acme.finance.investor.commitment.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CommitmentMappingEngine engine = CommitmentMappingEngines.defaultCommitmentMappingEngine();
        CommitmentMapping item = CommitmentMappings.newCommitmentMapping("code-384", "label-193");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
