package com.acme.finance.regreport.validation.validationmapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalValidationDigestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SeasonalValidationDigestRequiredCodeRule rule = new SeasonalValidationDigestRequiredCodeRule("seasonal validation digest needs an entry");
        SeasonalValidationDigest item = SeasonalValidationDigests.newSeasonalValidationDigest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
