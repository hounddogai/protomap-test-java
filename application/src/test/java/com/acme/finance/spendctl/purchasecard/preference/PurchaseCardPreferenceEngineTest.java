package com.acme.finance.spendctl.purchasecard.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PurchaseCardPreferenceEngine engine = PurchaseCardPreferenceEngines.defaultPurchaseCardPreferenceEngine();
        PurchaseCardPreference item = PurchaseCardPreferences.newPurchaseCardPreference("code-603", "title-484");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
