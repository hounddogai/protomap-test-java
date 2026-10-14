package com.acme.finance.closeops.accrual.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualAllocationSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        AccrualAllocationSequenceRangeRule rule = new AccrualAllocationSequenceRangeRule(120, 1000);
        AccrualAllocation item = AccrualAllocations.newAccrualAllocation("x", "y");
        item.setSequence(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
