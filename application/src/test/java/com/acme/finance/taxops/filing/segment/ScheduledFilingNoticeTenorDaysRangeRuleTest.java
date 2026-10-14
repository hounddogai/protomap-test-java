package com.acme.finance.taxops.filing.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledFilingNoticeTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        ScheduledFilingNoticeTenorDaysRangeRule rule = new ScheduledFilingNoticeTenorDaysRangeRule(32, 1000);
        ScheduledFilingNotice item = ScheduledFilingNotices.newScheduledFilingNotice("x", "y");
        item.setTenorDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
