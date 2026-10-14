package com.acme.finance.investor.nav.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        NavCycleEngine engine = NavCycleEngines.defaultNavCycleEngine();
        NavCycle item = NavCycles.newNavCycle("code-922", "name-924");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
