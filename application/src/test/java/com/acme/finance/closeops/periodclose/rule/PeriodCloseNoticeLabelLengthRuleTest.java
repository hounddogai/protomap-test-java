package com.acme.finance.closeops.periodclose.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseNoticeLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PeriodCloseNoticeLabelLengthRule rule = new PeriodCloseNoticeLabelLengthRule(80);
        PeriodCloseNotice item = PeriodCloseNotices.newPeriodCloseNotice("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
