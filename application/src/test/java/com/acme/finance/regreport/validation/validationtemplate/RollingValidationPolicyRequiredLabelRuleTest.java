package com.acme.finance.regreport.validation.validationtemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingValidationPolicyRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        RollingValidationPolicyRequiredLabelRule rule = new RollingValidationPolicyRequiredLabelRule("rolling validation policy needs a value");
        RollingValidationPolicy item = RollingValidationPolicies.newRollingValidationPolicy("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
