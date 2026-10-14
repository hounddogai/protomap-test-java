package com.acme.finance.cashmgmt.sweep.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SeasonalSweepGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalSweepGroupEngine engine = SeasonalSweepGroupEngines.defaultSeasonalSweepGroupEngine(Flags.newRegistry());
        SeasonalSweepGroup item = SeasonalSweepGroups.newSeasonalSweepGroup("code-613", "name-360");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
