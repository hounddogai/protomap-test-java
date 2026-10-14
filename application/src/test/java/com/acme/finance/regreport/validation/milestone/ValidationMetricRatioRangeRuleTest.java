package com.acme.finance.regreport.validation.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationMetricRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        ValidationMetricRatioRangeRule rule = new ValidationMetricRatioRangeRule(2.5, 988.1);
        ValidationMetric item = ValidationMetrics.newValidationMetric("x", "y");
        item.setRatio(989.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
