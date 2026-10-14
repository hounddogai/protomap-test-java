package com.acme.finance.investor.allocation.pendingallocationadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedAllocationAdjustmentRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CappedAllocationAdjustmentRequiredLabelRule rule = new CappedAllocationAdjustmentRequiredLabelRule("capped allocation adjustment needs a value");
        CappedAllocationAdjustment item = CappedAllocationAdjustments.newCappedAllocationAdjustment("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
