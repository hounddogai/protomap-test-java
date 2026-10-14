package com.acme.finance.regreport.validation.validationtemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingValidationPolicyLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        RollingValidationPolicyLabelLengthRule rule = new RollingValidationPolicyLabelLengthRule(255);
        RollingValidationPolicy item = RollingValidationPolicies.newRollingValidationPolicy("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
