package com.acme.finance.spendctl.receipt.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptSlotLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ReceiptSlotLabelLengthRule rule = new ReceiptSlotLabelLengthRule(16);
        ReceiptSlot item = ReceiptSlots.newReceiptSlot("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
