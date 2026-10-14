package com.acme.finance.taxops.withholding.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingMetricUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        WithholdingMetricUpdatedAtRangeRule rule = new WithholdingMetricUpdatedAtRangeRule(32, 64);
        WithholdingMetric item = WithholdingMetrics.newWithholdingMetric("x", "y");
        item.setUpdatedAt(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
