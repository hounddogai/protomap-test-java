package com.acme.finance.leasing.rightofuse.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingRightOfUseAllocationRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        PendingRightOfUseAllocationRatioRangeRule rule = new PendingRightOfUseAllocationRatioRangeRule(6.9, 4289.2);
        PendingRightOfUseAllocation item = PendingRightOfUseAllocations.newPendingRightOfUseAllocation("x", "y");
        item.setRatio(4290.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
