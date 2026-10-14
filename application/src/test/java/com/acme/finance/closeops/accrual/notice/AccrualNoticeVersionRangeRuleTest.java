package com.acme.finance.closeops.accrual.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualNoticeVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        AccrualNoticeVersionRangeRule rule = new AccrualNoticeVersionRangeRule(16, 3600);
        AccrualNotice item = AccrualNotices.newAccrualNotice("x", "y");
        item.setVersion(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
