package com.acme.finance.taxops.withholding.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackWithholdingDigestRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        FallbackWithholdingDigestRequiredTitleRule rule = new FallbackWithholdingDigestRequiredTitleRule("fallback withholding digest needs an entry");
        FallbackWithholdingDigest item = FallbackWithholdingDigests.newFallbackWithholdingDigest("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
