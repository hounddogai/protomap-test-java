package com.acme.finance.investor.fund.fundmetric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyFundMetricFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        LegacyFundMetricFxRateRangeRule rule = new LegacyFundMetricFxRateRangeRule(4.0, 2436.7);
        LegacyFundMetric item = LegacyFundMetrics.newLegacyFundMetric("x", "y");
        item.setFxRate(2438.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
