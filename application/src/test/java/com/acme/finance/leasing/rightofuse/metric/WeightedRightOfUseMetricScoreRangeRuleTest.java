package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedRightOfUseMetricScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        WeightedRightOfUseMetricScoreRangeRule rule = new WeightedRightOfUseMetricScoreRangeRule(6.1, 3524.3);
        WeightedRightOfUseMetric item = WeightedRightOfUseMetrics.newWeightedRightOfUseMetric("x", "y");
        item.setScore(3525.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
