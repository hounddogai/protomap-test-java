package com.acme.finance.investor.commitment.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedCommitmentBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedCommitmentBaselineEngine engine = WeightedCommitmentBaselineEngines.defaultWeightedCommitmentBaselineEngine(Flags.newRegistry());
        WeightedCommitmentBaseline item = WeightedCommitmentBaselines.newWeightedCommitmentBaseline("code-412", "name-37");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
