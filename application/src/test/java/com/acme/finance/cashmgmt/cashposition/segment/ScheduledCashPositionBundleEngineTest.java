package com.acme.finance.cashmgmt.cashposition.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledCashPositionBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledCashPositionBundleEngine engine = ScheduledCashPositionBundleEngines.defaultScheduledCashPositionBundleEngine();
        ScheduledCashPositionBundle item = ScheduledCashPositionBundles.newScheduledCashPositionBundle("code-833", "title-492");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
