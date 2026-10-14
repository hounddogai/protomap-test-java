package com.acme.finance.fpna.allocation.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationBundleSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        AllocationBundleSequenceRangeRule rule = new AllocationBundleSequenceRangeRule(16, 80);
        AllocationBundle item = AllocationBundles.newAllocationBundle("x", "y");
        item.setSequence(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
