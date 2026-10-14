package com.acme.finance.regreport.validation.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationDigestRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ValidationDigestRequiredNameRule rule = new ValidationDigestRequiredNameRule("validation digest needs an entry");
        ValidationDigest item = ValidationDigests.newValidationDigest("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
