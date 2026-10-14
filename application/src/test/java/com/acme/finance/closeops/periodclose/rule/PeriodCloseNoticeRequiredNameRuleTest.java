package com.acme.finance.closeops.periodclose.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseNoticeRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PeriodCloseNoticeRequiredNameRule rule = new PeriodCloseNoticeRequiredNameRule("period close notice needs this field");
        PeriodCloseNotice item = PeriodCloseNotices.newPeriodCloseNotice("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
