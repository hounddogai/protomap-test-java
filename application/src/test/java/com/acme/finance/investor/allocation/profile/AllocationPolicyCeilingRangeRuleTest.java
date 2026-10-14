package com.acme.finance.investor.allocation.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationPolicyCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        AllocationPolicyCeilingRangeRule rule = new AllocationPolicyCeilingRangeRule(1.0, 693.7);
        AllocationPolicy item = AllocationPolicies.newAllocationPolicy("x", "y");
        item.setCeiling(695.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
