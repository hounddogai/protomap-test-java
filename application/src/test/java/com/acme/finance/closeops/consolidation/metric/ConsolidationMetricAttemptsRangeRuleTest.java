package com.acme.finance.closeops.consolidation.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationMetricAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        ConsolidationMetricAttemptsRangeRule rule = new ConsolidationMetricAttemptsRangeRule(1000, 1000);
        ConsolidationMetric item = ConsolidationMetrics.newConsolidationMetric("x", "y");
        item.setAttempts(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
