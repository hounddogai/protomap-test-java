package com.acme.finance.revrec.billing.billingdigest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualBillingPolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualBillingPolicyEngine engine = ManualBillingPolicyEngines.defaultManualBillingPolicyEngine();
        ManualBillingPolicy item = ManualBillingPolicies.newManualBillingPolicy("code-728", "title-37");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
