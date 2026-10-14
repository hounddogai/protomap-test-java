package com.acme.finance.investor.fund.fundmetric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyFundMetricCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        LegacyFundMetricCapacityRangeRule rule = new LegacyFundMetricCapacityRangeRule(255, 86400);
        LegacyFundMetric item = LegacyFundMetrics.newLegacyFundMetric("x", "y");
        item.setCapacity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
