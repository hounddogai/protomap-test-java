package com.acme.finance.investor.allocation.allocationadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryAllocationAdjustmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PrimaryAllocationAdjustmentCodeLengthRule rule = new PrimaryAllocationAdjustmentCodeLengthRule(64);
        PrimaryAllocationAdjustment item = PrimaryAllocationAdjustments.newPrimaryAllocationAdjustment("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
