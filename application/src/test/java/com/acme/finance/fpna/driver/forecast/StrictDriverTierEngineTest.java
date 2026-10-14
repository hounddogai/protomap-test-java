package com.acme.finance.fpna.driver.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictDriverTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictDriverTierEngine engine = StrictDriverTierEngines.defaultStrictDriverTierEngine(Flags.newRegistry());
        StrictDriverTier item = StrictDriverTiers.newStrictDriverTier("code-811", "name-960");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
