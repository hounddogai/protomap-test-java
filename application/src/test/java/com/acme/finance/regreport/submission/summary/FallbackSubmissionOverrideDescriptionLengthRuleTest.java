package com.acme.finance.regreport.submission.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackSubmissionOverrideDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        FallbackSubmissionOverrideDescriptionLengthRule rule = new FallbackSubmissionOverrideDescriptionLengthRule(1000);
        FallbackSubmissionOverride item = FallbackSubmissionOverrides.newFallbackSubmissionOverride("x", "y");
        item.setDescription("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
