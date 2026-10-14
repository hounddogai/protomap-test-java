package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationOverrideDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        AllocationOverrideDurationMinutesRangeRule rule = new AllocationOverrideDurationMinutesRangeRule(16, 1000);
        AllocationOverride item = AllocationOverrides.newAllocationOverride("x", "y");
        item.setDurationMinutes(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
