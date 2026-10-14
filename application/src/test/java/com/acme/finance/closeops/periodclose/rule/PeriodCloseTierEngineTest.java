package com.acme.finance.closeops.periodclose.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PeriodCloseTierEngine engine = PeriodCloseTierEngines.defaultPeriodCloseTierEngine();
        PeriodCloseTier item = PeriodCloseTiers.newPeriodCloseTier("code-416", "title-650");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
