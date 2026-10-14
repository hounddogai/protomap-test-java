package com.acme.finance.spendctl.policybreach.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachAllocationRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        PolicyBreachAllocationRequiredChecksumRule rule = new PolicyBreachAllocationRequiredChecksumRule("policy breach allocation needs an entry");
        PolicyBreachAllocation item = PolicyBreachAllocations.newPolicyBreachAllocation("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
