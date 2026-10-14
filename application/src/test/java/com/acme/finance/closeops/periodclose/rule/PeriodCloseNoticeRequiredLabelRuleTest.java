package com.acme.finance.closeops.periodclose.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseNoticeRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PeriodCloseNoticeRequiredLabelRule rule = new PeriodCloseNoticeRequiredLabelRule("period close notice needs an entry");
        PeriodCloseNotice item = PeriodCloseNotices.newPeriodCloseNotice("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
