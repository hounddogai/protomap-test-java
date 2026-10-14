package com.acme.finance.investor.allocation.pendingallocationadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedAllocationAdjustmentGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        CappedAllocationAdjustmentGlAccountLengthRule rule = new CappedAllocationAdjustmentGlAccountLengthRule(80);
        CappedAllocationAdjustment item = CappedAllocationAdjustments.newCappedAllocationAdjustment("x", "y");
        item.setGlAccount("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
