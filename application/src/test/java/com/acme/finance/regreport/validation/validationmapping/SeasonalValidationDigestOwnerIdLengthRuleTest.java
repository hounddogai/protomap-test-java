package com.acme.finance.regreport.validation.validationmapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalValidationDigestOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        SeasonalValidationDigestOwnerIdLengthRule rule = new SeasonalValidationDigestOwnerIdLengthRule(120);
        SeasonalValidationDigest item = SeasonalValidationDigests.newSeasonalValidationDigest("x", "y");
        item.setOwnerId("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
