package com.acme.finance.taxops.nexus.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientNexusMetricCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LenientNexusMetricCodeLengthRule rule = new LenientNexusMetricCodeLengthRule(32);
        LenientNexusMetric item = LenientNexusMetrics.newLenientNexusMetric("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
