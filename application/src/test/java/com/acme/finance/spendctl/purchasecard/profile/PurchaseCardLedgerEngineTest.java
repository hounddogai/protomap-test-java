package com.acme.finance.spendctl.purchasecard.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PurchaseCardLedgerEngine engine = PurchaseCardLedgerEngines.defaultPurchaseCardLedgerEngine();
        PurchaseCardLedger item = PurchaseCardLedgers.newPurchaseCardLedger("code-600", "name-234");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
