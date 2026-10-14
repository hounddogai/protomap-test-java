package com.acme.finance.credit.covenant.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CovenantVarianceEngine engine = CovenantVarianceEngines.defaultCovenantVarianceEngine();
        CovenantVariance item = CovenantVariances.newCovenantVariance("code-706", "title-307");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
