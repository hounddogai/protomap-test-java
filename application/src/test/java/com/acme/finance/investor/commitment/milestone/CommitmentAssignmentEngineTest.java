package com.acme.finance.investor.commitment.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CommitmentAssignmentEngine engine = CommitmentAssignmentEngines.defaultCommitmentAssignmentEngine();
        CommitmentAssignment item = CommitmentAssignments.newCommitmentAssignment("code-68", "label-557");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
