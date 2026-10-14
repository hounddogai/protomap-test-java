package com.acme.finance.spendctl.policybreach.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachAllocationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PolicyBreachAllocationRequiredCodeRule rule = new PolicyBreachAllocationRequiredCodeRule("policy breach allocation needs an entry");
        PolicyBreachAllocation item = PolicyBreachAllocations.newPolicyBreachAllocation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
