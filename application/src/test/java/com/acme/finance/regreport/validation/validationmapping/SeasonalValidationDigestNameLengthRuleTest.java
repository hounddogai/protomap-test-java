package com.acme.finance.regreport.validation.validationmapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalValidationDigestNameLengthRuleTest {
    @Test
    void flagsALongName() {
        SeasonalValidationDigestNameLengthRule rule = new SeasonalValidationDigestNameLengthRule(64);
        SeasonalValidationDigest item = SeasonalValidationDigests.newSeasonalValidationDigest("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
