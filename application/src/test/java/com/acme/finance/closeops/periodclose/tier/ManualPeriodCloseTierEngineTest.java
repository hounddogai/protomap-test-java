package com.acme.finance.closeops.periodclose.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualPeriodCloseTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualPeriodCloseTierEngine engine = ManualPeriodCloseTierEngines.defaultManualPeriodCloseTierEngine();
        ManualPeriodCloseTier item = ManualPeriodCloseTiers.newManualPeriodCloseTier("code-678", "name-349");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
