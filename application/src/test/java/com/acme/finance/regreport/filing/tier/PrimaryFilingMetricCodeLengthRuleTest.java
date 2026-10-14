package com.acme.finance.regreport.filing.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryFilingMetricCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PrimaryFilingMetricCodeLengthRule rule = new PrimaryFilingMetricCodeLengthRule(1000);
        PrimaryFilingMetric item = PrimaryFilingMetrics.newPrimaryFilingMetric("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
