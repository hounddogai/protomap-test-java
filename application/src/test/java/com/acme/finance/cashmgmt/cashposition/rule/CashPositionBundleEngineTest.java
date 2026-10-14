package com.acme.finance.cashmgmt.cashposition.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CashPositionBundleEngine engine = CashPositionBundleEngines.defaultCashPositionBundleEngine();
        CashPositionBundle item = CashPositionBundles.newCashPositionBundle("code-517", "name-219");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
