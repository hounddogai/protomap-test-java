package com.acme.finance.regreport.statutoryreturn.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnNoticeRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        StatutoryReturnNoticeRequiredNameRule rule = new StatutoryReturnNoticeRequiredNameRule("statutory return notice needs an entry");
        StatutoryReturnNotice item = StatutoryReturnNotices.newStatutoryReturnNotice("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
