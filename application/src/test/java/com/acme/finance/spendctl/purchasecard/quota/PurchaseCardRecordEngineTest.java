package com.acme.finance.spendctl.purchasecard.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PurchaseCardRecordEngine engine = PurchaseCardRecordEngines.defaultPurchaseCardRecordEngine();
        PurchaseCardRecord item = PurchaseCardRecords.newPurchaseCardRecord("code-384", "label-520");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
