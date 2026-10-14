package com.acme.finance.regreport.filing.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryFilingMetricScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        PrimaryFilingMetricScoreRangeRule rule = new PrimaryFilingMetricScoreRangeRule(8.3, 1730.9);
        PrimaryFilingMetric item = PrimaryFilingMetrics.newPrimaryFilingMetric("x", "y");
        item.setScore(1732.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
