package com.acme.finance.revrec.schedule.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleSummaryEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        ScheduleSummaryEndsAtRangeRule rule = new ScheduleSummaryEndsAtRangeRule(16, 80);
        ScheduleSummary item = ScheduleSummaries.newScheduleSummary("x", "y");
        item.setEndsAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
