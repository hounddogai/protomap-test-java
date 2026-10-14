package com.acme.finance.taxops.filing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingNoticeChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        FilingNoticeChannelLengthRule rule = new FilingNoticeChannelLengthRule(32);
        FilingNotice item = FilingNotices.newFilingNotice("x", "y");
        item.setChannel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
