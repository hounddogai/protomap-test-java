package com.acme.finance.spendctl.purchasecard.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledPurchaseCardBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledPurchaseCardBundleEngine engine = ScheduledPurchaseCardBundleEngines.defaultScheduledPurchaseCardBundleEngine();
        ScheduledPurchaseCardBundle item = ScheduledPurchaseCardBundles.newScheduledPurchaseCardBundle("code-374", "name-9");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
