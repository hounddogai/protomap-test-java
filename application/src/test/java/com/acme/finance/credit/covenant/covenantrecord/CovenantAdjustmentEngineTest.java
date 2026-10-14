package com.acme.finance.credit.covenant.covenantrecord;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantAdjustmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CovenantAdjustmentEngine engine = CovenantAdjustmentEngines.defaultCovenantAdjustmentEngine();
        CovenantAdjustment item = CovenantAdjustments.newCovenantAdjustment("code-974", "name-975");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
