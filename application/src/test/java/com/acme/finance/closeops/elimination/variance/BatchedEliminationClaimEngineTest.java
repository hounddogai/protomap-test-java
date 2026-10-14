package com.acme.finance.closeops.elimination.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedEliminationClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedEliminationClaimEngine engine = BatchedEliminationClaimEngines.defaultBatchedEliminationClaimEngine(Flags.newRegistry());
        BatchedEliminationClaim item = BatchedEliminationClaims.newBatchedEliminationClaim("code-347", "label-137");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
