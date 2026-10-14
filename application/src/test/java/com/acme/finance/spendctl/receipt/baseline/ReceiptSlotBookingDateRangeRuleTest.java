package com.acme.finance.spendctl.receipt.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptSlotBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        ReceiptSlotBookingDateRangeRule rule = new ReceiptSlotBookingDateRangeRule(120, 255);
        ReceiptSlot item = ReceiptSlots.newReceiptSlot("x", "y");
        item.setBookingDate(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
