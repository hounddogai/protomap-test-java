package com.acme.finance.regreport.validation.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationDigestStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        ValidationDigestStartsAtRangeRule rule = new ValidationDigestStartsAtRangeRule(16, 1000);
        ValidationDigest item = ValidationDigests.newValidationDigest("x", "y");
        item.setStartsAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
