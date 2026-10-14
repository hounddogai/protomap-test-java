package com.acme.finance.fpna.allocation.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationOverrideExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        AllocationOverrideExposureRangeRule rule = new AllocationOverrideExposureRangeRule(3.0, 3210.1);
        AllocationOverride item = AllocationOverrides.newAllocationOverride("x", "y");
        item.setExposure(3211.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
