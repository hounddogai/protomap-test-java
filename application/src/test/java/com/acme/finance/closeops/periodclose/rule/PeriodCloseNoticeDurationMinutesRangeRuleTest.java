package com.acme.finance.closeops.periodclose.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseNoticeDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        PeriodCloseNoticeDurationMinutesRangeRule rule = new PeriodCloseNoticeDurationMinutesRangeRule(16, 86400);
        PeriodCloseNotice item = PeriodCloseNotices.newPeriodCloseNotice("x", "y");
        item.setDurationMinutes(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
