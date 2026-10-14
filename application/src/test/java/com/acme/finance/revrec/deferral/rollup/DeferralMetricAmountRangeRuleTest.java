package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralMetricAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        DeferralMetricAmountRangeRule rule = new DeferralMetricAmountRangeRule(0.2, 2921.4);
        DeferralMetric item = DeferralMetrics.newDeferralMetric("x", "y");
        item.setAmount(2922.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
