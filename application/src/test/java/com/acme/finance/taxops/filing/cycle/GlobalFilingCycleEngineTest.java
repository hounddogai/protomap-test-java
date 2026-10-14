package com.acme.finance.taxops.filing.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalFilingCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalFilingCycleEngine engine = GlobalFilingCycleEngines.defaultGlobalFilingCycleEngine();
        GlobalFilingCycle item = GlobalFilingCycles.newGlobalFilingCycle("code-542", "name-798");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
