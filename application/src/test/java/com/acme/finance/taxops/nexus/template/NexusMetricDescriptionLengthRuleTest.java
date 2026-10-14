package com.acme.finance.taxops.nexus.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusMetricDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        NexusMetricDescriptionLengthRule rule = new NexusMetricDescriptionLengthRule(32);
        NexusMetric item = NexusMetrics.newNexusMetric("x", "y");
        item.setDescription("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
