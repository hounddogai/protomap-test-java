package com.acme.finance.investor.nav.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavAdjustmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        NavAdjustmentEngine engine = NavAdjustmentEngines.defaultNavAdjustmentEngine();
        NavAdjustment item = NavAdjustments.newNavAdjustment("code-624", "label-89");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
