package com.acme.finance.revrec.billing.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalBillingNoticeBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        RegionalBillingNoticeBookingDateRangeRule rule = new RegionalBillingNoticeBookingDateRangeRule(32, 3600);
        RegionalBillingNotice item = RegionalBillingNotices.newRegionalBillingNotice("x", "y");
        item.setBookingDate(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
