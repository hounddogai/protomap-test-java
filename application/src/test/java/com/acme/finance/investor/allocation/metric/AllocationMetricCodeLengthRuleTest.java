package com.acme.finance.investor.allocation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationMetricCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AllocationMetricCodeLengthRule rule = new AllocationMetricCodeLengthRule(255);
        AllocationMetric item = AllocationMetrics.newAllocationMetric("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
