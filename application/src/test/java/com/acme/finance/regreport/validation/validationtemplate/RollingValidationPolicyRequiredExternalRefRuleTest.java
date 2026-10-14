package com.acme.finance.regreport.validation.validationtemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingValidationPolicyRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        RollingValidationPolicyRequiredExternalRefRule rule = new RollingValidationPolicyRequiredExternalRefRule("rolling validation policy needs this field");
        RollingValidationPolicy item = RollingValidationPolicies.newRollingValidationPolicy("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
