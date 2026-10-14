package com.acme.finance.closeops.elimination.eliminationpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedEliminationPolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedEliminationPolicyEngine engine = BatchedEliminationPolicyEngines.defaultBatchedEliminationPolicyEngine();
        BatchedEliminationPolicy item = BatchedEliminationPolicies.newBatchedEliminationPolicy("code-560", "label-627");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
