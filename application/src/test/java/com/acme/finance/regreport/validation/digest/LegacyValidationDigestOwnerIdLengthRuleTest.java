package com.acme.finance.regreport.validation.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyValidationDigestOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        LegacyValidationDigestOwnerIdLengthRule rule = new LegacyValidationDigestOwnerIdLengthRule(80);
        LegacyValidationDigest item = LegacyValidationDigests.newLegacyValidationDigest("x", "y");
        item.setOwnerId("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
