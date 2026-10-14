package com.acme.finance.regreport.filing.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryFilingMetricRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PrimaryFilingMetricRequiredTitleRule rule = new PrimaryFilingMetricRequiredTitleRule("primary filing metric needs an entry");
        PrimaryFilingMetric item = PrimaryFilingMetrics.newPrimaryFilingMetric("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
