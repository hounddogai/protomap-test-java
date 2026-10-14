package com.acme.finance.investor.fund.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundMetricRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        FundMetricRequiredNameRule rule = new FundMetricRequiredNameRule("fund metric needs an entry");
        FundMetric item = FundMetrics.newFundMetric("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
