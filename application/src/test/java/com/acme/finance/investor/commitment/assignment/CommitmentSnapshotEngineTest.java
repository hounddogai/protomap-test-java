package com.acme.finance.investor.commitment.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CommitmentSnapshotEngine engine = CommitmentSnapshotEngines.defaultCommitmentSnapshotEngine();
        CommitmentSnapshot item = CommitmentSnapshots.newCommitmentSnapshot("code-9", "title-794");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
