package com.acme.finance.credit.covenant.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedCovenantCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedCovenantCycleEngine engine = CappedCovenantCycleEngines.defaultCappedCovenantCycleEngine();
        CappedCovenantCycle item = CappedCovenantCycles.newCappedCovenantCycle("code-398", "title-238");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
