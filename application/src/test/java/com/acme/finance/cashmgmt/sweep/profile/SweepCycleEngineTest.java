package com.acme.finance.cashmgmt.sweep.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SweepCycleEngine engine = SweepCycleEngines.defaultSweepCycleEngine();
        SweepCycle item = SweepCycles.newSweepCycle("code-363", "title-525");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
