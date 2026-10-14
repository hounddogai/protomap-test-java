package com.acme.finance.regreport.validation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationMetricRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ValidationMetricRequiredTitleRule rule = new ValidationMetricRequiredTitleRule("validation metric needs a value");
        ValidationMetric item = ValidationMetrics.newValidationMetric("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
