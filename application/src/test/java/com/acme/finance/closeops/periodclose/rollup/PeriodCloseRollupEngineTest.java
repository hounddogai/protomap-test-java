package com.acme.finance.closeops.periodclose.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PeriodCloseRollupEngine engine = PeriodCloseRollupEngines.defaultPeriodCloseRollupEngine();
        PeriodCloseRollup item = PeriodCloseRollups.newPeriodCloseRollup("code-939", "name-8");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
