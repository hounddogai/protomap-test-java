package com.acme.finance.taxops.filing.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingMetricCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FilingMetricCodeLengthRule rule = new FilingMetricCodeLengthRule(16);
        FilingMetric item = FilingMetrics.newFilingMetric("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
