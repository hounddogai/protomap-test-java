package com.acme.finance.revrec.schedule.globalschedulebatch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalScheduleMetricRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SeasonalScheduleMetricRequiredCodeRule rule = new SeasonalScheduleMetricRequiredCodeRule("seasonal schedule metric needs an entry");
        SeasonalScheduleMetric item = SeasonalScheduleMetrics.newSeasonalScheduleMetric("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
