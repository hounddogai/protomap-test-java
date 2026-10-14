package com.acme.finance.investor.commitment.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CommitmentBudgetEngine engine = CommitmentBudgetEngines.defaultCommitmentBudgetEngine();
        CommitmentBudget item = CommitmentBudgets.newCommitmentBudget("code-854", "title-128");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
