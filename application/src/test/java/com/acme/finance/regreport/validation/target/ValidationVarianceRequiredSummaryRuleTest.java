package com.acme.finance.regreport.validation.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationVarianceRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        ValidationVarianceRequiredSummaryRule rule = new ValidationVarianceRequiredSummaryRule("validation variance needs a value");
        ValidationVariance item = ValidationVariances.newValidationVariance("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
