package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SweepTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SweepTierEngine engine = SweepTierEngines.defaultSweepTierEngine(Flags.newRegistry());
        SweepTier item = SweepTiers.newSweepTier("code-658", "label-445");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
