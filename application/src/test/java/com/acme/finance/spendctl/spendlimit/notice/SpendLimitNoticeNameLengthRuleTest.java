package com.acme.finance.spendctl.spendlimit.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitNoticeNameLengthRuleTest {
    @Test
    void flagsALongName() {
        SpendLimitNoticeNameLengthRule rule = new SpendLimitNoticeNameLengthRule(255);
        SpendLimitNotice item = SpendLimitNotices.newSpendLimitNotice("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
