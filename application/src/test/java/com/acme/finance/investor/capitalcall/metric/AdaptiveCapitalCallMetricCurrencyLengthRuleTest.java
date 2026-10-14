package com.acme.finance.investor.capitalcall.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveCapitalCallMetricCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        AdaptiveCapitalCallMetricCurrencyLengthRule rule = new AdaptiveCapitalCallMetricCurrencyLengthRule(120);
        AdaptiveCapitalCallMetric item = AdaptiveCapitalCallMetrics.newAdaptiveCapitalCallMetric("x", "y");
        item.setCurrency("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
