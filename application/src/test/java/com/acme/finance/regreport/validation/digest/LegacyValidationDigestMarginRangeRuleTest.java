package com.acme.finance.regreport.validation.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyValidationDigestMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        LegacyValidationDigestMarginRangeRule rule = new LegacyValidationDigestMarginRangeRule(8.6, 347.0);
        LegacyValidationDigest item = LegacyValidationDigests.newLegacyValidationDigest("x", "y");
        item.setMargin(348.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
