package com.acme.finance.fpna.variance.variancethreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledVarianceThresholdMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        ScheduledVarianceThresholdMaximumRangeRule rule = new ScheduledVarianceThresholdMaximumRangeRule(1.2, 2794.0);
        ScheduledVarianceThreshold item = ScheduledVarianceThresholds.newScheduledVarianceThreshold("x", "y");
        item.setMaximum(2795.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
