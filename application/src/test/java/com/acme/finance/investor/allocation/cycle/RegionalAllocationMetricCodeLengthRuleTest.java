package com.acme.finance.investor.allocation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalAllocationMetricCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RegionalAllocationMetricCodeLengthRule rule = new RegionalAllocationMetricCodeLengthRule(1000);
        RegionalAllocationMetric item = RegionalAllocationMetrics.newRegionalAllocationMetric("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
