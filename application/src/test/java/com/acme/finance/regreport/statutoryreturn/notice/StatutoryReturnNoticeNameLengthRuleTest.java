package com.acme.finance.regreport.statutoryreturn.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnNoticeNameLengthRuleTest {
    @Test
    void flagsALongName() {
        StatutoryReturnNoticeNameLengthRule rule = new StatutoryReturnNoticeNameLengthRule(16);
        StatutoryReturnNotice item = StatutoryReturnNotices.newStatutoryReturnNotice("x", "y");
        item.setName("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
