package com.acme.finance.spendctl.policybreach.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachPlanNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PolicyBreachPlanNameLengthRule rule = new PolicyBreachPlanNameLengthRule(120);
        PolicyBreachPlan item = PolicyBreachPlans.newPolicyBreachPlan("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
