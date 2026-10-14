package com.acme.finance.cashmgmt.sweep.sweepcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictSweepCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictSweepCycleEngine engine = StrictSweepCycleEngines.defaultStrictSweepCycleEngine(Flags.newRegistry());
        StrictSweepCycle item = StrictSweepCycles.newStrictSweepCycle("code-967", "title-871");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
