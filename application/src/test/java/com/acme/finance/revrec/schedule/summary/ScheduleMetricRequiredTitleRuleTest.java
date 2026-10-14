package com.acme.finance.revrec.schedule.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleMetricRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ScheduleMetricRequiredTitleRule rule = new ScheduleMetricRequiredTitleRule("schedule metric needs a value");
        ScheduleMetric item = ScheduleMetrics.newScheduleMetric("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
