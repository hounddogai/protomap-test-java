package com.acme.finance.regreport.validation.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationVarianceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ValidationVarianceRequiredCodeRule rule = new ValidationVarianceRequiredCodeRule("validation variance needs a value");
        ValidationVariance item = ValidationVariances.newValidationVariance("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
