package com.acme.finance.investor.allocation.pendingallocationadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedAllocationAdjustmentLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        CappedAllocationAdjustmentLabelLengthRule rule = new CappedAllocationAdjustmentLabelLengthRule(1000);
        CappedAllocationAdjustment item = CappedAllocationAdjustments.newCappedAllocationAdjustment("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
