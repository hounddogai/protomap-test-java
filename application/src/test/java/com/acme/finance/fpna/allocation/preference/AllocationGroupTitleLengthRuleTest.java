package com.acme.finance.fpna.allocation.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationGroupTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        AllocationGroupTitleLengthRule rule = new AllocationGroupTitleLengthRule(3600);
        AllocationGroup item = AllocationGroups.newAllocationGroup("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
