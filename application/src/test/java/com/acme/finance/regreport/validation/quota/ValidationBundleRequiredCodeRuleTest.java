package com.acme.finance.regreport.validation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationBundleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ValidationBundleRequiredCodeRule rule = new ValidationBundleRequiredCodeRule("validation bundle needs a value");
        ValidationBundle item = ValidationBundles.newValidationBundle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
