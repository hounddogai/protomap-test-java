package com.acme.finance.regreport.filing.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingMetricWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        FilingMetricWeightRangeRule rule = new FilingMetricWeightRangeRule(2.8, 4139.6);
        FilingMetric item = FilingMetrics.newFilingMetric("x", "y");
        item.setWeight(4141.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
