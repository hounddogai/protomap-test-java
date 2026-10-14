package com.acme.finance.investor.commitment.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CommitmentBundleEngine engine = CommitmentBundleEngines.defaultCommitmentBundleEngine();
        CommitmentBundle item = CommitmentBundles.newCommitmentBundle("code-988", "name-832");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
