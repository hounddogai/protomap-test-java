package com.acme.finance.closeops.periodclose.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseNoticeNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PeriodCloseNoticeNameLengthRule rule = new PeriodCloseNoticeNameLengthRule(80);
        PeriodCloseNotice item = PeriodCloseNotices.newPeriodCloseNotice("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
