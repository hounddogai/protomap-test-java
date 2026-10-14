package com.acme.finance.investor.fund.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundMetricNameLengthRuleTest {
    @Test
    void flagsALongName() {
        FundMetricNameLengthRule rule = new FundMetricNameLengthRule(1000);
        FundMetric item = FundMetrics.newFundMetric("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
