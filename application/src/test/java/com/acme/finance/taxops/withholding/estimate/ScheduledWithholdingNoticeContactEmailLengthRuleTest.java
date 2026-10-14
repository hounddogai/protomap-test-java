package com.acme.finance.taxops.withholding.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledWithholdingNoticeContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        ScheduledWithholdingNoticeContactEmailLengthRule rule = new ScheduledWithholdingNoticeContactEmailLengthRule(255);
        ScheduledWithholdingNotice item = ScheduledWithholdingNotices.newScheduledWithholdingNotice("x", "y");
        item.setContactEmail("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
