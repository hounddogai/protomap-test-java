package com.acme.finance.leasing.rightofuse.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingRightOfUseAllocationCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        PendingRightOfUseAllocationCeilingRangeRule rule = new PendingRightOfUseAllocationCeilingRangeRule(7.3, 1248.3);
        PendingRightOfUseAllocation item = PendingRightOfUseAllocations.newPendingRightOfUseAllocation("x", "y");
        item.setCeiling(1249.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
