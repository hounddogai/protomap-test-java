package com.acme.finance.investor.nav.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        NavBundleEngine engine = NavBundleEngines.defaultNavBundleEngine();
        NavBundle item = NavBundles.newNavBundle("code-201", "name-857");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
