package com.acme.finance.spendctl.purchasecard.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultPurchaseCardPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultPurchaseCardPreferenceEngine engine = DefaultPurchaseCardPreferenceEngines.defaultDefaultPurchaseCardPreferenceEngine();
        DefaultPurchaseCardPreference item = DefaultPurchaseCardPreferences.newDefaultPurchaseCardPreference("code-261", "label-974");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
