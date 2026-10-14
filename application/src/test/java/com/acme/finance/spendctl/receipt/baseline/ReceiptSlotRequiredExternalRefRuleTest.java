package com.acme.finance.spendctl.receipt.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptSlotRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        ReceiptSlotRequiredExternalRefRule rule = new ReceiptSlotRequiredExternalRefRule("receipt slot needs a value");
        ReceiptSlot item = ReceiptSlots.newReceiptSlot("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
