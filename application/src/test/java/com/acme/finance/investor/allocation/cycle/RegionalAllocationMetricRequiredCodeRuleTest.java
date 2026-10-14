package com.acme.finance.investor.allocation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalAllocationMetricRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RegionalAllocationMetricRequiredCodeRule rule = new RegionalAllocationMetricRequiredCodeRule("regional allocation metric needs a value");
        RegionalAllocationMetric item = RegionalAllocationMetrics.newRegionalAllocationMetric("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
