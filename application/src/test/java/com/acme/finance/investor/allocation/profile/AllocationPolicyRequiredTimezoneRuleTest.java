package com.acme.finance.investor.allocation.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationPolicyRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        AllocationPolicyRequiredTimezoneRule rule = new AllocationPolicyRequiredTimezoneRule("allocation policy needs an entry");
        AllocationPolicy item = AllocationPolicies.newAllocationPolicy("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
