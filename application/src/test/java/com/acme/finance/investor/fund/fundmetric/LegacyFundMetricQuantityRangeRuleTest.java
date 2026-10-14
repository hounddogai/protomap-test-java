package com.acme.finance.investor.fund.fundmetric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyFundMetricQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        LegacyFundMetricQuantityRangeRule rule = new LegacyFundMetricQuantityRangeRule(32, 120);
        LegacyFundMetric item = LegacyFundMetrics.newLegacyFundMetric("x", "y");
        item.setQuantity(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
