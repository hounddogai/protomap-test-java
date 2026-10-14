package com.acme.finance.taxops.filing.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingNoticeBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        FilingNoticeBookingDateRangeRule rule = new FilingNoticeBookingDateRangeRule(32, 120);
        FilingNotice item = FilingNotices.newFilingNotice("x", "y");
        item.setBookingDate(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
