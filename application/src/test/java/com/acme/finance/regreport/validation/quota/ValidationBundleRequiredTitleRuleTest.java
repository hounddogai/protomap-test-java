package com.acme.finance.regreport.validation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationBundleRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ValidationBundleRequiredTitleRule rule = new ValidationBundleRequiredTitleRule("validation bundle needs an entry");
        ValidationBundle item = ValidationBundles.newValidationBundle("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
