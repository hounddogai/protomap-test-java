package com.acme.finance.regreport.validation.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationRuleTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        ValidationRuleTaxRateRangeRule rule = new ValidationRuleTaxRateRangeRule(6.7, 95.1);
        ValidationRule item = ValidationRules.newValidationRule("x", "y");
        item.setTaxRate(96.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
