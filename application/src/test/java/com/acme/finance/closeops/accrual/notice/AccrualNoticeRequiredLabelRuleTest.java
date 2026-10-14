package com.acme.finance.closeops.accrual.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualNoticeRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        AccrualNoticeRequiredLabelRule rule = new AccrualNoticeRequiredLabelRule("accrual notice needs this field");
        AccrualNotice item = AccrualNotices.newAccrualNotice("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
