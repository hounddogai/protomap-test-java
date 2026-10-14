package com.acme.finance.fpna.allocation.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationGroupSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        AllocationGroupSequenceRangeRule rule = new AllocationGroupSequenceRangeRule(64, 3600);
        AllocationGroup item = AllocationGroups.newAllocationGroup("x", "y");
        item.setSequence(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
