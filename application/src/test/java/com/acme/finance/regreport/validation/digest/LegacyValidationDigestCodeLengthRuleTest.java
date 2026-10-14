package com.acme.finance.regreport.validation.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyValidationDigestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LegacyValidationDigestCodeLengthRule rule = new LegacyValidationDigestCodeLengthRule(86400);
        LegacyValidationDigest item = LegacyValidationDigests.newLegacyValidationDigest("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
