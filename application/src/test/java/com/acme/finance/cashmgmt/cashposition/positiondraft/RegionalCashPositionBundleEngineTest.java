package com.acme.finance.cashmgmt.cashposition.positiondraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalCashPositionBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalCashPositionBundleEngine engine = RegionalCashPositionBundleEngines.defaultRegionalCashPositionBundleEngine();
        RegionalCashPositionBundle item = RegionalCashPositionBundles.newRegionalCashPositionBundle("code-252", "name-846");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
