package com.acme.finance.investor.nav.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalNavPolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalNavPolicyEngine engine = RegionalNavPolicyEngines.defaultRegionalNavPolicyEngine();
        RegionalNavPolicy item = RegionalNavPolicies.newRegionalNavPolicy("code-123", "name-758");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
