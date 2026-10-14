package com.acme.finance.leasing.rightofuse.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseMetricMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        RightOfUseMetricMinimumRangeRule rule = new RightOfUseMetricMinimumRangeRule(4.5, 4792.1);
        RightOfUseMetric item = RightOfUseMetrics.newRightOfUseMetric("x", "y");
        item.setMinimum(4793.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
