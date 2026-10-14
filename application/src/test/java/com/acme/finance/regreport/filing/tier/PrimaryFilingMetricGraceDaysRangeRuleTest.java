package com.acme.finance.regreport.filing.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryFilingMetricGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        PrimaryFilingMetricGraceDaysRangeRule rule = new PrimaryFilingMetricGraceDaysRangeRule(64, 120);
        PrimaryFilingMetric item = PrimaryFilingMetrics.newPrimaryFilingMetric("x", "y");
        item.setGraceDays(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
