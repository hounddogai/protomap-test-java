package com.acme.finance.taxops.filing.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledFilingNoticeRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScheduledFilingNoticeRequiredCodeRule rule = new ScheduledFilingNoticeRequiredCodeRule("scheduled filing notice needs this field");
        ScheduledFilingNotice item = ScheduledFilingNotices.newScheduledFilingNotice("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
