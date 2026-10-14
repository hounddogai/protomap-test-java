package com.acme.finance.regreport.filing.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingMetricRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        FilingMetricRevisionRangeRule rule = new FilingMetricRevisionRangeRule(255, 86400);
        FilingMetric item = FilingMetrics.newFilingMetric("x", "y");
        item.setRevision(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
