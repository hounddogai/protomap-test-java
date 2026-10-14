package com.acme.finance.investor.fund.fundmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyFundMetricRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LegacyFundMetricRequiredCodeRule rule = new LegacyFundMetricRequiredCodeRule("legacy fund metric needs this field");
        LegacyFundMetric item = LegacyFundMetrics.newLegacyFundMetric("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
