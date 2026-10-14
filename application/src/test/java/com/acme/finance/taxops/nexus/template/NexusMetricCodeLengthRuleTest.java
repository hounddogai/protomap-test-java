package com.acme.finance.taxops.nexus.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusMetricCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        NexusMetricCodeLengthRule rule = new NexusMetricCodeLengthRule(86400);
        NexusMetric item = NexusMetrics.newNexusMetric("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
