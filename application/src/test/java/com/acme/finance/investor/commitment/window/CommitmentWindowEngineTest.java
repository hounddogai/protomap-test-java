package com.acme.finance.investor.commitment.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CommitmentWindowEngine engine = CommitmentWindowEngines.defaultCommitmentWindowEngine();
        CommitmentWindow item = CommitmentWindows.newCommitmentWindow("code-587", "name-699");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
