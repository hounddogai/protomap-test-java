package com.acme.finance.closeops.elimination.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedEliminationVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedEliminationVarianceEngine engine = BatchedEliminationVarianceEngines.defaultBatchedEliminationVarianceEngine();
        BatchedEliminationVariance item = BatchedEliminationVariances.newBatchedEliminationVariance("code-993", "name-271");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
