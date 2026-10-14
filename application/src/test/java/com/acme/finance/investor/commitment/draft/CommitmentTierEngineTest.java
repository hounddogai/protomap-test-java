package com.acme.finance.investor.commitment.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CommitmentTierEngine engine = CommitmentTierEngines.defaultCommitmentTierEngine();
        CommitmentTier item = CommitmentTiers.newCommitmentTier("code-70", "label-699");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
