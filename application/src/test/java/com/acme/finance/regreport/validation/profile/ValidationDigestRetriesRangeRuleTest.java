package com.acme.finance.regreport.validation.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationDigestRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        ValidationDigestRetriesRangeRule rule = new ValidationDigestRetriesRangeRule(255, 86400);
        ValidationDigest item = ValidationDigests.newValidationDigest("x", "y");
        item.setRetries(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
