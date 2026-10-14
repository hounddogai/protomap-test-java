package com.acme.finance.closeops.accrual.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AccrualTierEngine engine = AccrualTierEngines.defaultAccrualTierEngine();
        AccrualTier item = AccrualTiers.newAccrualTier("code-982", "name-993");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
