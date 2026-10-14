package com.acme.finance.regreport.submission.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveSubmissionDraftCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AdaptiveSubmissionDraftCodeLengthRule rule = new AdaptiveSubmissionDraftCodeLengthRule(86400);
        AdaptiveSubmissionDraft item = AdaptiveSubmissionDrafts.newAdaptiveSubmissionDraft("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
