package com.acme.finance.taxops.withholding.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledWithholdingNoticeRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScheduledWithholdingNoticeRequiredCodeRule rule = new ScheduledWithholdingNoticeRequiredCodeRule("scheduled withholding notice needs this field");
        ScheduledWithholdingNotice item = ScheduledWithholdingNotices.newScheduledWithholdingNotice("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
