package com.acme.finance.regreport.submission.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackSubmissionOverrideRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        FallbackSubmissionOverrideRequiredNameRule rule = new FallbackSubmissionOverrideRequiredNameRule("fallback submission override needs this field");
        FallbackSubmissionOverride item = FallbackSubmissionOverrides.newFallbackSubmissionOverride("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
