package com.acme.finance.closeops.consolidation.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationMetricPriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        ConsolidationMetricPriorityRangeRule rule = new ConsolidationMetricPriorityRangeRule(16, 120);
        ConsolidationMetric item = ConsolidationMetrics.newConsolidationMetric("x", "y");
        item.setPriority(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
