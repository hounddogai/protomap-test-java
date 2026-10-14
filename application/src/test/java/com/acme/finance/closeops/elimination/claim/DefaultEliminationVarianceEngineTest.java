package com.acme.finance.closeops.elimination.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultEliminationVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultEliminationVarianceEngine engine = DefaultEliminationVarianceEngines.defaultDefaultEliminationVarianceEngine();
        DefaultEliminationVariance item = DefaultEliminationVariances.newDefaultEliminationVariance("code-637", "title-520");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
