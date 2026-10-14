package com.acme.finance.closeops.accrual.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualNoticeSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        AccrualNoticeSourceLengthRule rule = new AccrualNoticeSourceLengthRule(120);
        AccrualNotice item = AccrualNotices.newAccrualNotice("x", "y");
        item.setSource("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
