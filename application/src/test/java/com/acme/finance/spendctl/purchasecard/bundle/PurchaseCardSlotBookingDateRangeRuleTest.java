package com.acme.finance.spendctl.purchasecard.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardSlotBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        PurchaseCardSlotBookingDateRangeRule rule = new PurchaseCardSlotBookingDateRangeRule(64, 1000);
        PurchaseCardSlot item = PurchaseCardSlots.newPurchaseCardSlot("x", "y");
        item.setBookingDate(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
