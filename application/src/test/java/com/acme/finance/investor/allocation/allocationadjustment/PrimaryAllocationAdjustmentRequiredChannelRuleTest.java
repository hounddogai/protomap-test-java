package com.acme.finance.investor.allocation.allocationadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryAllocationAdjustmentRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        PrimaryAllocationAdjustmentRequiredChannelRule rule = new PrimaryAllocationAdjustmentRequiredChannelRule("primary allocation adjustment needs this field");
        PrimaryAllocationAdjustment item = PrimaryAllocationAdjustments.newPrimaryAllocationAdjustment("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
