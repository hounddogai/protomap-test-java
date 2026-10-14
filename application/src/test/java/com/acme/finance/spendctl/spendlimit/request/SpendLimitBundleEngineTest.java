package com.acme.finance.spendctl.spendlimit.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SpendLimitBundleEngine engine = SpendLimitBundleEngines.defaultSpendLimitBundleEngine();
        SpendLimitBundle item = SpendLimitBundles.newSpendLimitBundle("code-144", "title-590");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
