package com.acme.finance.revrec.schedule.globalschedulebatch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalScheduleMetricBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        SeasonalScheduleMetricBatchSizeRangeRule rule = new SeasonalScheduleMetricBatchSizeRangeRule(64, 255);
        SeasonalScheduleMetric item = SeasonalScheduleMetrics.newSeasonalScheduleMetric("x", "y");
        item.setBatchSize(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
