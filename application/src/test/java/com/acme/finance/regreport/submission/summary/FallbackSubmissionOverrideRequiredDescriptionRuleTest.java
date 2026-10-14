package com.acme.finance.regreport.submission.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackSubmissionOverrideRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        FallbackSubmissionOverrideRequiredDescriptionRule rule = new FallbackSubmissionOverrideRequiredDescriptionRule("fallback submission override needs this field");
        FallbackSubmissionOverride item = FallbackSubmissionOverrides.newFallbackSubmissionOverride("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
