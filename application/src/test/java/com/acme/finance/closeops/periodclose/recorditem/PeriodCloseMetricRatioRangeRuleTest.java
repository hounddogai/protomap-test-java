package com.acme.finance.closeops.periodclose.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseMetricRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        PeriodCloseMetricRatioRangeRule rule = new PeriodCloseMetricRatioRangeRule(4.2, 2598.7);
        PeriodCloseMetric item = PeriodCloseMetrics.newPeriodCloseMetric("x", "y");
        item.setRatio(2600.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
