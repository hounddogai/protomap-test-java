package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralMetricCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        DeferralMetricCeilingRangeRule rule = new DeferralMetricCeilingRangeRule(3.3, 97.8);
        DeferralMetric item = DeferralMetrics.newDeferralMetric("x", "y");
        item.setCeiling(99.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
