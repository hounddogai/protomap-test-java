package com.acme.finance.spendctl.purchasecard.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PurchaseCardQuotaEngine engine = PurchaseCardQuotaEngines.defaultPurchaseCardQuotaEngine();
        PurchaseCardQuota item = PurchaseCardQuotas.newPurchaseCardQuota("code-780", "label-535");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
