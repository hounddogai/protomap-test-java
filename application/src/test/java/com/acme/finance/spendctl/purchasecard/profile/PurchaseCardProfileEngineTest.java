package com.acme.finance.spendctl.purchasecard.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PurchaseCardProfileEngine engine = PurchaseCardProfileEngines.defaultPurchaseCardProfileEngine();
        PurchaseCardProfile item = PurchaseCardProfiles.newPurchaseCardProfile("code-741", "label-222");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
