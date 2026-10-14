package com.acme.finance.regreport.validation.validationtemplate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingValidationPolicyTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        RollingValidationPolicyTaxRateRangeRule rule = new RollingValidationPolicyTaxRateRangeRule(0.1, 1901.4);
        RollingValidationPolicy item = RollingValidationPolicies.newRollingValidationPolicy("x", "y");
        item.setTaxRate(1902.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
