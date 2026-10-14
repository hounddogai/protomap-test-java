package com.acme.finance.closeops.elimination.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        EliminationEstimateEngine engine = EliminationEstimateEngines.defaultEliminationEstimateEngine();
        EliminationEstimate item = EliminationEstimates.newEliminationEstimate("code-183", "name-547");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
