package com.acme.finance.regreport.validation.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationVarianceVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        ValidationVarianceVersionRangeRule rule = new ValidationVarianceVersionRangeRule(64, 80);
        ValidationVariance item = ValidationVariances.newValidationVariance("x", "y");
        item.setVersion(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
