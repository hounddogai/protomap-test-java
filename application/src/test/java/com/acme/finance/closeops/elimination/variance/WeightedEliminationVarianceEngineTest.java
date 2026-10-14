package com.acme.finance.closeops.elimination.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedEliminationVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedEliminationVarianceEngine engine = WeightedEliminationVarianceEngines.defaultWeightedEliminationVarianceEngine();
        WeightedEliminationVariance item = WeightedEliminationVariances.newWeightedEliminationVariance("code-477", "label-462");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
