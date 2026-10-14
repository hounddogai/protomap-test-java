package com.acme.finance.fpna.variance.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceMetricEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        VarianceMetricEntityCodeLengthRule rule = new VarianceMetricEntityCodeLengthRule(1000);
        VarianceMetric item = VarianceMetrics.newVarianceMetric("x", "y");
        item.setEntityCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
