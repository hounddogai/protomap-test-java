package com.acme.finance.investor.nav.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledNavAdjustmentBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        ScheduledNavAdjustmentBookingDateRangeRule rule = new ScheduledNavAdjustmentBookingDateRangeRule(16, 32);
        ScheduledNavAdjustment item = ScheduledNavAdjustments.newScheduledNavAdjustment("x", "y");
        item.setBookingDate(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
