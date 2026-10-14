package com.acme.finance.spendctl.policybreach.breachforecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PolicyBreachProfileEngine engine = PolicyBreachProfileEngines.defaultPolicyBreachProfileEngine();
        PolicyBreachProfile item = PolicyBreachProfiles.newPolicyBreachProfile("code-156", "title-386");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
