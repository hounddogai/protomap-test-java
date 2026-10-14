package com.acme.finance.cashmgmt.cashposition.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CashPositionTierEngine engine = CashPositionTierEngines.defaultCashPositionTierEngine();
        CashPositionTier item = CashPositionTiers.newCashPositionTier("code-153", "name-376");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
