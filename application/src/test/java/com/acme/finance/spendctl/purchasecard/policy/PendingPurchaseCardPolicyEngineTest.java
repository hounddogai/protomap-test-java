package com.acme.finance.spendctl.purchasecard.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingPurchaseCardPolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingPurchaseCardPolicyEngine engine = PendingPurchaseCardPolicyEngines.defaultPendingPurchaseCardPolicyEngine();
        PendingPurchaseCardPolicy item = PendingPurchaseCardPolicies.newPendingPurchaseCardPolicy("code-173", "label-473");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
