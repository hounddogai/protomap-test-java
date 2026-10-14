package com.acme.finance.fpna.allocation.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationOverrideRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        AllocationOverrideRegionLengthRule rule = new AllocationOverrideRegionLengthRule(3600);
        AllocationOverride item = AllocationOverrides.newAllocationOverride("x", "y");
        item.setRegion("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
