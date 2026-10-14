package com.acme.finance.regreport.validation.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationMetricRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        ValidationMetricRevisionRangeRule rule = new ValidationMetricRevisionRangeRule(64, 86400);
        ValidationMetric item = ValidationMetrics.newValidationMetric("x", "y");
        item.setRevision(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
