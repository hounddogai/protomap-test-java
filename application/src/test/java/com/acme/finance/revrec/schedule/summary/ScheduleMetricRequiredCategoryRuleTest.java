package com.acme.finance.revrec.schedule.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleMetricRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        ScheduleMetricRequiredCategoryRule rule = new ScheduleMetricRequiredCategoryRule("schedule metric needs a value");
        ScheduleMetric item = ScheduleMetrics.newScheduleMetric("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
