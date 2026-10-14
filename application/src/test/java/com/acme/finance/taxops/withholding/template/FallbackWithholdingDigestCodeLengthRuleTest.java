package com.acme.finance.taxops.withholding.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackWithholdingDigestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FallbackWithholdingDigestCodeLengthRule rule = new FallbackWithholdingDigestCodeLengthRule(3600);
        FallbackWithholdingDigest item = FallbackWithholdingDigests.newFallbackWithholdingDigest("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
