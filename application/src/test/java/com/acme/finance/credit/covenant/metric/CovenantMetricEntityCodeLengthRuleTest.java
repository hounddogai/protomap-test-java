package com.acme.finance.credit.covenant.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantMetricEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        CovenantMetricEntityCodeLengthRule rule = new CovenantMetricEntityCodeLengthRule(16);
        CovenantMetric item = CovenantMetrics.newCovenantMetric("x", "y");
        item.setEntityCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
