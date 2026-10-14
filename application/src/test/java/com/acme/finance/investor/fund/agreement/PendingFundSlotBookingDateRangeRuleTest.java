package com.acme.finance.investor.fund.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingFundSlotBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        PendingFundSlotBookingDateRangeRule rule = new PendingFundSlotBookingDateRangeRule(16, 64);
        PendingFundSlot item = PendingFundSlots.newPendingFundSlot("x", "y");
        item.setBookingDate(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
