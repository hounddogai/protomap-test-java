package com.acme.finance.investor.allocation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationMetricRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AllocationMetricRequiredCodeRule rule = new AllocationMetricRequiredCodeRule("allocation metric needs an entry");
        AllocationMetric item = AllocationMetrics.newAllocationMetric("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
