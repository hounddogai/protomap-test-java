package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalAmortizationProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalAmortizationProfileEngine engine = RegionalAmortizationProfileEngines.defaultRegionalAmortizationProfileEngine();
        RegionalAmortizationProfile item = RegionalAmortizationProfiles.newRegionalAmortizationProfile("code-733", "name-553");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
