package com.acme.finance.taxops.withholding.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackWithholdingDigestRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        FallbackWithholdingDigestRequiredSummaryRule rule = new FallbackWithholdingDigestRequiredSummaryRule("fallback withholding digest needs an entry");
        FallbackWithholdingDigest item = FallbackWithholdingDigests.newFallbackWithholdingDigest("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
