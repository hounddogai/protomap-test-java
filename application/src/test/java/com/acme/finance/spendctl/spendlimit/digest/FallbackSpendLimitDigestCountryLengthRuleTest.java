package com.acme.finance.spendctl.spendlimit.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackSpendLimitDigestCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        FallbackSpendLimitDigestCountryLengthRule rule = new FallbackSpendLimitDigestCountryLengthRule(32);
        FallbackSpendLimitDigest item = FallbackSpendLimitDigests.newFallbackSpendLimitDigest("x", "y");
        item.setCountry("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
