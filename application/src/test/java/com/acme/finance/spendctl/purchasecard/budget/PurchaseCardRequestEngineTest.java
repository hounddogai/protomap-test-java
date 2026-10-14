package com.acme.finance.spendctl.purchasecard.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PurchaseCardRequestEngine engine = PurchaseCardRequestEngines.defaultPurchaseCardRequestEngine();
        PurchaseCardRequest item = PurchaseCardRequests.newPurchaseCardRequest("code-72", "title-46");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
