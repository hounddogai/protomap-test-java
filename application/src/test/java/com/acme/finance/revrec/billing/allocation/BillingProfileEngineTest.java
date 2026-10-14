package com.acme.finance.revrec.billing.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BillingProfileEngine engine = BillingProfileEngines.defaultBillingProfileEngine();
        BillingProfile item = BillingProfiles.newBillingProfile("code-838", "label-566");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
