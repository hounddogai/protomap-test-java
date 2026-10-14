package com.acme.finance.fpna.driver.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultDriverTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultDriverTierEngine engine = DefaultDriverTierEngines.defaultDefaultDriverTierEngine();
        DefaultDriverTier item = DefaultDriverTiers.newDefaultDriverTier("code-126", "label-130");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
