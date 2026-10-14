package com.acme.finance.taxops.withholding.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackWithholdingDigestSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        FallbackWithholdingDigestSummaryLengthRule rule = new FallbackWithholdingDigestSummaryLengthRule(16);
        FallbackWithholdingDigest item = FallbackWithholdingDigests.newFallbackWithholdingDigest("x", "y");
        item.setSummary("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
