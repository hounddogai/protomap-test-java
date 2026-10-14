package com.acme.finance.taxops.filing.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingMetricRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        FilingMetricRequiredNameRule rule = new FilingMetricRequiredNameRule("filing metric needs this field");
        FilingMetric item = FilingMetrics.newFilingMetric("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
