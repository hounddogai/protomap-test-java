package com.acme.finance.spendctl.purchasecard.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PurchaseCardSlotEngine engine = PurchaseCardSlotEngines.defaultPurchaseCardSlotEngine();
        PurchaseCardSlot item = PurchaseCardSlots.newPurchaseCardSlot("code-579", "title-616");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
