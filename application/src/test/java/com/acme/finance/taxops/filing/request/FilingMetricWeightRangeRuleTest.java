package com.acme.finance.taxops.filing.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingMetricWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        FilingMetricWeightRangeRule rule = new FilingMetricWeightRangeRule(1.8, 2091.3);
        FilingMetric item = FilingMetrics.newFilingMetric("x", "y");
        item.setWeight(2092.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
