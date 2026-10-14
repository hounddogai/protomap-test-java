package com.acme.finance.closeops.accrual.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualNoticeGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        AccrualNoticeGraceDaysRangeRule rule = new AccrualNoticeGraceDaysRangeRule(32, 3600);
        AccrualNotice item = AccrualNotices.newAccrualNotice("x", "y");
        item.setGraceDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
