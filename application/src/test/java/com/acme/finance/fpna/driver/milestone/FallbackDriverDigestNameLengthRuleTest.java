package com.acme.finance.fpna.driver.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackDriverDigestNameLengthRuleTest {
    @Test
    void flagsALongName() {
        FallbackDriverDigestNameLengthRule rule = new FallbackDriverDigestNameLengthRule(86400);
        FallbackDriverDigest item = FallbackDriverDigests.newFallbackDriverDigest("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
