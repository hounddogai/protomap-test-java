package com.acme.finance.taxops.withholding.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackWithholdingDigestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackWithholdingDigestRequiredCodeRule rule = new FallbackWithholdingDigestRequiredCodeRule("fallback withholding digest needs an entry");
        FallbackWithholdingDigest item = FallbackWithholdingDigests.newFallbackWithholdingDigest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
