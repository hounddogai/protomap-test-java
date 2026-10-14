package com.acme.finance.revrec.schedule.globalschedulebatch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalScheduleMetricNameLengthRuleTest {
    @Test
    void flagsALongName() {
        SeasonalScheduleMetricNameLengthRule rule = new SeasonalScheduleMetricNameLengthRule(32);
        SeasonalScheduleMetric item = SeasonalScheduleMetrics.newSeasonalScheduleMetric("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
