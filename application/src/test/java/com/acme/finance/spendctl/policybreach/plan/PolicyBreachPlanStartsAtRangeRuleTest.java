package com.acme.finance.spendctl.policybreach.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachPlanStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        PolicyBreachPlanStartsAtRangeRule rule = new PolicyBreachPlanStartsAtRangeRule(1000, 86400);
        PolicyBreachPlan item = PolicyBreachPlans.newPolicyBreachPlan("x", "y");
        item.setStartsAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
