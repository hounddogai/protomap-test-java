package com.acme.finance.investor.nav.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavNoticeCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        NavNoticeCodeLengthRule rule = new NavNoticeCodeLengthRule(1000);
        NavNotice item = NavNotices.newNavNotice("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
