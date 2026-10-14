package com.acme.finance.revrec.schedule.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleMetricTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ScheduleMetricTitleLengthRule rule = new ScheduleMetricTitleLengthRule(32);
        ScheduleMetric item = ScheduleMetrics.newScheduleMetric("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
