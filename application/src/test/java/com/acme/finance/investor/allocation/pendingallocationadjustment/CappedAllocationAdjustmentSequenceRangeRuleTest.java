package com.acme.finance.investor.allocation.pendingallocationadjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedAllocationAdjustmentSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        CappedAllocationAdjustmentSequenceRangeRule rule = new CappedAllocationAdjustmentSequenceRangeRule(1000, 3600);
        CappedAllocationAdjustment item = CappedAllocationAdjustments.newCappedAllocationAdjustment("x", "y");
        item.setSequence(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
