package com.acme.finance.investor.allocation.allocationadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryAllocationAdjustmentNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PrimaryAllocationAdjustmentNameLengthRule rule = new PrimaryAllocationAdjustmentNameLengthRule(1000);
        PrimaryAllocationAdjustment item = PrimaryAllocationAdjustments.newPrimaryAllocationAdjustment("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
