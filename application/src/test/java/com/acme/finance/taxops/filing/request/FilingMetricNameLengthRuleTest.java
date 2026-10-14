package com.acme.finance.taxops.filing.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingMetricNameLengthRuleTest {
    @Test
    void flagsALongName() {
        FilingMetricNameLengthRule rule = new FilingMetricNameLengthRule(64);
        FilingMetric item = FilingMetrics.newFilingMetric("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
