package com.acme.finance.investor.allocation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationMetricRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AllocationMetricRequiredNameRule rule = new AllocationMetricRequiredNameRule("allocation metric needs a value");
        AllocationMetric item = AllocationMetrics.newAllocationMetric("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
