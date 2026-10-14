package com.acme.finance.revrec.schedule.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedScheduleSummaryGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        CappedScheduleSummaryGraceDaysRangeRule rule = new CappedScheduleSummaryGraceDaysRangeRule(32, 3600);
        CappedScheduleSummary item = CappedScheduleSummaries.newCappedScheduleSummary("x", "y");
        item.setGraceDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
