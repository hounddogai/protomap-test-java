package com.acme.finance.closeops.accrual.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualAllocationSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        AccrualAllocationSegmentLengthRule rule = new AccrualAllocationSegmentLengthRule(16);
        AccrualAllocation item = AccrualAllocations.newAccrualAllocation("x", "y");
        item.setSegment("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
