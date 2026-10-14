package com.acme.finance.fpna.driver.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalDriverNoticeBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        GlobalDriverNoticeBookingDateRangeRule rule = new GlobalDriverNoticeBookingDateRangeRule(120, 3600);
        GlobalDriverNotice item = GlobalDriverNotices.newGlobalDriverNotice("x", "y");
        item.setBookingDate(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
