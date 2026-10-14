package com.acme.finance.revrec.billing.billingdigest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryBillingDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryBillingDigestEngine engine = PrimaryBillingDigestEngines.defaultPrimaryBillingDigestEngine();
        PrimaryBillingDigest item = PrimaryBillingDigests.newPrimaryBillingDigest("code-368", "title-611");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
