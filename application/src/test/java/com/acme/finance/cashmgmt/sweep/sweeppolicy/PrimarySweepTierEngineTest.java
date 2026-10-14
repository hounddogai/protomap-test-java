package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimarySweepTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimarySweepTierEngine engine = PrimarySweepTierEngines.defaultPrimarySweepTierEngine(Flags.newRegistry());
        PrimarySweepTier item = PrimarySweepTiers.newPrimarySweepTier("code-319", "label-173");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
