package com.acme.finance.regreport.statutoryreturn.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnNoticeCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StatutoryReturnNoticeCodeLengthRule rule = new StatutoryReturnNoticeCodeLengthRule(80);
        StatutoryReturnNotice item = StatutoryReturnNotices.newStatutoryReturnNotice("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
