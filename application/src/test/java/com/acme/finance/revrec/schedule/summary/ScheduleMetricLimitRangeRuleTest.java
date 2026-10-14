package com.acme.finance.revrec.schedule.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleMetricLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        ScheduleMetricLimitRangeRule rule = new ScheduleMetricLimitRangeRule(80, 120);
        ScheduleMetric item = ScheduleMetrics.newScheduleMetric("x", "y");
        item.setLimit(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
