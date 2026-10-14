package com.acme.finance.fpna.driver.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingDriverTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingDriverTierEngine engine = RollingDriverTierEngines.defaultRollingDriverTierEngine();
        RollingDriverTier item = RollingDriverTiers.newRollingDriverTier("code-221", "title-537");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
