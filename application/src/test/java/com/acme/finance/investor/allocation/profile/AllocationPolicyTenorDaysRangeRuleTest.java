package com.acme.finance.investor.allocation.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationPolicyTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        AllocationPolicyTenorDaysRangeRule rule = new AllocationPolicyTenorDaysRangeRule(16, 80);
        AllocationPolicy item = AllocationPolicies.newAllocationPolicy("x", "y");
        item.setTenorDays(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
