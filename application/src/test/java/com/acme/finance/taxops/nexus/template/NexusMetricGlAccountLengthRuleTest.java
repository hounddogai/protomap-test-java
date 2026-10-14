package com.acme.finance.taxops.nexus.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusMetricGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        NexusMetricGlAccountLengthRule rule = new NexusMetricGlAccountLengthRule(255);
        NexusMetric item = NexusMetrics.newNexusMetric("x", "y");
        item.setGlAccount("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
