package com.acme.finance.taxops.nexus.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusMetricRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        NexusMetricRequiredCodeRule rule = new NexusMetricRequiredCodeRule("nexus metric needs a value");
        NexusMetric item = NexusMetrics.newNexusMetric("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
