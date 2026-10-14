package com.acme.finance.credit.covenant.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantMetricChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        CovenantMetricChecksumLengthRule rule = new CovenantMetricChecksumLengthRule(86400);
        CovenantMetric item = CovenantMetrics.newCovenantMetric("x", "y");
        item.setChecksum("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
