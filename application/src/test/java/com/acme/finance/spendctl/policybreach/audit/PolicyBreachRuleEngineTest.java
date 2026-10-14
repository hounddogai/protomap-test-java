package com.acme.finance.spendctl.policybreach.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PolicyBreachRuleEngine engine = PolicyBreachRuleEngines.defaultPolicyBreachRuleEngine();
        PolicyBreachRule item = PolicyBreachRules.newPolicyBreachRule("code-536", "name-895");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
