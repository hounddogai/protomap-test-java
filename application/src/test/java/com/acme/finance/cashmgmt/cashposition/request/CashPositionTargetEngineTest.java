package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CashPositionTargetEngine engine = CashPositionTargetEngines.defaultCashPositionTargetEngine();
        CashPositionTarget item = CashPositionTargets.newCashPositionTarget("code-156", "name-764");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
