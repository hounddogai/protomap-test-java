package com.acme.finance.regreport.filing.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryFilingMetricRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PrimaryFilingMetricRequiredCodeRule rule = new PrimaryFilingMetricRequiredCodeRule("primary filing metric needs an entry");
        PrimaryFilingMetric item = PrimaryFilingMetrics.newPrimaryFilingMetric("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
