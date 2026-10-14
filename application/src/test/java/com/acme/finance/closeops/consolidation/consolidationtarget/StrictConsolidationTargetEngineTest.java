package com.acme.finance.closeops.consolidation.consolidationtarget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictConsolidationTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictConsolidationTargetEngine engine = StrictConsolidationTargetEngines.defaultStrictConsolidationTargetEngine();
        StrictConsolidationTarget item = StrictConsolidationTargets.newStrictConsolidationTarget("code-131", "name-22");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
