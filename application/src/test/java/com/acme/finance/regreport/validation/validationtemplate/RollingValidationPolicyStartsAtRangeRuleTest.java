package com.acme.finance.regreport.validation.validationtemplate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingValidationPolicyStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        RollingValidationPolicyStartsAtRangeRule rule = new RollingValidationPolicyStartsAtRangeRule(16, 64);
        RollingValidationPolicy item = RollingValidationPolicies.newRollingValidationPolicy("x", "y");
        item.setStartsAt(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
