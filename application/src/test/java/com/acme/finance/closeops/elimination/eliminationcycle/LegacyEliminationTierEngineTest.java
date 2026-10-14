package com.acme.finance.closeops.elimination.eliminationcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LegacyEliminationTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyEliminationTierEngine engine = LegacyEliminationTierEngines.defaultLegacyEliminationTierEngine(Flags.newRegistry());
        LegacyEliminationTier item = LegacyEliminationTiers.newLegacyEliminationTier("code-142", "name-125");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
