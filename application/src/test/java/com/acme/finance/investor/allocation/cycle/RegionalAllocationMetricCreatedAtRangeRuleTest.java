package com.acme.finance.investor.allocation.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalAllocationMetricCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        RegionalAllocationMetricCreatedAtRangeRule rule = new RegionalAllocationMetricCreatedAtRangeRule(64, 255);
        RegionalAllocationMetric item = RegionalAllocationMetrics.newRegionalAllocationMetric("x", "y");
        item.setCreatedAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
