package com.acme.finance.fpna.variance.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceMetricMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        VarianceMetricMinimumRangeRule rule = new VarianceMetricMinimumRangeRule(1.5, 4990.6);
        VarianceMetric item = VarianceMetrics.newVarianceMetric("x", "y");
        item.setMinimum(4992.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
