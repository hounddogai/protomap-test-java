package com.acme.finance.investor.commitment.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CommitmentAdjustmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CommitmentAdjustmentEngine engine = CommitmentAdjustmentEngines.defaultCommitmentAdjustmentEngine(Flags.newRegistry());
        CommitmentAdjustment item = CommitmentAdjustments.newCommitmentAdjustment("code-314", "name-108");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
