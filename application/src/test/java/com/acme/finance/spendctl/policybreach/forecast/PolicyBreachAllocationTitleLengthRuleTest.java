package com.acme.finance.spendctl.policybreach.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachAllocationTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PolicyBreachAllocationTitleLengthRule rule = new PolicyBreachAllocationTitleLengthRule(3600);
        PolicyBreachAllocation item = PolicyBreachAllocations.newPolicyBreachAllocation("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
