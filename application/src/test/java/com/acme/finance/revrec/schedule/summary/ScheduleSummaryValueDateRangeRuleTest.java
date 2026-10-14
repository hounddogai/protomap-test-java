package com.acme.finance.revrec.schedule.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleSummaryValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        ScheduleSummaryValueDateRangeRule rule = new ScheduleSummaryValueDateRangeRule(32, 1000);
        ScheduleSummary item = ScheduleSummaries.newScheduleSummary("x", "y");
        item.setValueDate(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
