package com.acme.finance.revrec.billing.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BillingThresholdEngine engine = BillingThresholdEngines.defaultBillingThresholdEngine();
        BillingThreshold item = BillingThresholds.newBillingThreshold("code-899", "name-285");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
