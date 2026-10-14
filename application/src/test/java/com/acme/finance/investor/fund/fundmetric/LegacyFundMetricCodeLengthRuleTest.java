package com.acme.finance.investor.fund.fundmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyFundMetricCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LegacyFundMetricCodeLengthRule rule = new LegacyFundMetricCodeLengthRule(1000);
        LegacyFundMetric item = LegacyFundMetrics.newLegacyFundMetric("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
