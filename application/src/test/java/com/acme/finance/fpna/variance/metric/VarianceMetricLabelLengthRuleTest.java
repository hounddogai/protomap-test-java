package com.acme.finance.fpna.variance.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceMetricLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        VarianceMetricLabelLengthRule rule = new VarianceMetricLabelLengthRule(120);
        VarianceMetric item = VarianceMetrics.newVarianceMetric("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
