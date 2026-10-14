package com.acme.finance.spendctl.receipt.receiptallocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyReceiptAllocationLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        LegacyReceiptAllocationLabelLengthRule rule = new LegacyReceiptAllocationLabelLengthRule(64);
        LegacyReceiptAllocation item = LegacyReceiptAllocations.newLegacyReceiptAllocation("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
