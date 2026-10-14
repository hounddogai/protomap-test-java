package com.acme.finance.cashmgmt.sweep.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SweepVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SweepVarianceEngine engine = SweepVarianceEngines.defaultSweepVarianceEngine(Flags.newRegistry());
        SweepVariance item = SweepVariances.newSweepVariance("code-179", "name-13");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
