package com.acme.finance.investor.allocation.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationPolicyExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        AllocationPolicyExposureRangeRule rule = new AllocationPolicyExposureRangeRule(1.5, 2510.4);
        AllocationPolicy item = AllocationPolicies.newAllocationPolicy("x", "y");
        item.setExposure(2511.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
