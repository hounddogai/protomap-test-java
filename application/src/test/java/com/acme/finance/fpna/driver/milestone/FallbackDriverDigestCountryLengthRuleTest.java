package com.acme.finance.fpna.driver.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackDriverDigestCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        FallbackDriverDigestCountryLengthRule rule = new FallbackDriverDigestCountryLengthRule(80);
        FallbackDriverDigest item = FallbackDriverDigests.newFallbackDriverDigest("x", "y");
        item.setCountry("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
