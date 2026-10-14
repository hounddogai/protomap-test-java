package com.acme.finance.investor.allocation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalAllocationMetricTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        RegionalAllocationMetricTitleLengthRule rule = new RegionalAllocationMetricTitleLengthRule(120);
        RegionalAllocationMetric item = RegionalAllocationMetrics.newRegionalAllocationMetric("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
