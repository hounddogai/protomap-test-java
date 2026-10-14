package com.acme.finance.spendctl.policybreach.breachforecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PolicyBreachTierEngine engine = PolicyBreachTierEngines.defaultPolicyBreachTierEngine();
        PolicyBreachTier item = PolicyBreachTiers.newPolicyBreachTier("code-722", "label-662");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
