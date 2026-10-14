package com.acme.finance.cashmgmt.sweep.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TieredSweepCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredSweepCycleEngine engine = TieredSweepCycleEngines.defaultTieredSweepCycleEngine(Flags.newRegistry());
        TieredSweepCycle item = TieredSweepCycles.newTieredSweepCycle("code-538", "name-750");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
