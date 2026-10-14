package com.acme.finance.fpna.allocation.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationOverrideLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        AllocationOverrideLabelLengthRule rule = new AllocationOverrideLabelLengthRule(255);
        AllocationOverride item = AllocationOverrides.newAllocationOverride("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
