package com.acme.finance.fpna.allocation.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationBundleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        AllocationBundleLabelLengthRule rule = new AllocationBundleLabelLengthRule(32);
        AllocationBundle item = AllocationBundles.newAllocationBundle("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
