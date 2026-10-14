package com.acme.finance.fpna.driver.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackDriverDigestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackDriverDigestRequiredCodeRule rule = new FallbackDriverDigestRequiredCodeRule("fallback driver digest needs an entry");
        FallbackDriverDigest item = FallbackDriverDigests.newFallbackDriverDigest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
