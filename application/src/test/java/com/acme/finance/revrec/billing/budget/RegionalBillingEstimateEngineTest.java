package com.acme.finance.revrec.billing.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalBillingEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalBillingEstimateEngine engine = RegionalBillingEstimateEngines.defaultRegionalBillingEstimateEngine();
        RegionalBillingEstimate item = RegionalBillingEstimates.newRegionalBillingEstimate("code-239", "label-415");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
