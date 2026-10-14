package com.acme.finance.spendctl.spendlimit.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitNoticeCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SpendLimitNoticeCodeLengthRule rule = new SpendLimitNoticeCodeLengthRule(80);
        SpendLimitNotice item = SpendLimitNotices.newSpendLimitNotice("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
