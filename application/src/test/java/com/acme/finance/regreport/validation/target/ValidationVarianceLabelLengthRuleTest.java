package com.acme.finance.regreport.validation.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationVarianceLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ValidationVarianceLabelLengthRule rule = new ValidationVarianceLabelLengthRule(86400);
        ValidationVariance item = ValidationVariances.newValidationVariance("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
