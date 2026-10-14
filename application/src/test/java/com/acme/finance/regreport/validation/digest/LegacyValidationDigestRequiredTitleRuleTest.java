package com.acme.finance.regreport.validation.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyValidationDigestRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        LegacyValidationDigestRequiredTitleRule rule = new LegacyValidationDigestRequiredTitleRule("legacy validation digest needs this field");
        LegacyValidationDigest item = LegacyValidationDigests.newLegacyValidationDigest("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
