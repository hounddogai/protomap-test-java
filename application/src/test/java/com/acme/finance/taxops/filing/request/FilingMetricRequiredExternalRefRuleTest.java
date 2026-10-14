package com.acme.finance.taxops.filing.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingMetricRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        FilingMetricRequiredExternalRefRule rule = new FilingMetricRequiredExternalRefRule("filing metric needs this field");
        FilingMetric item = FilingMetrics.newFilingMetric("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
