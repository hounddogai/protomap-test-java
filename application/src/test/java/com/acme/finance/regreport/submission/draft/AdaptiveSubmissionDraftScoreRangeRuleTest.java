package com.acme.finance.regreport.submission.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveSubmissionDraftScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        AdaptiveSubmissionDraftScoreRangeRule rule = new AdaptiveSubmissionDraftScoreRangeRule(9.7, 1389.7);
        AdaptiveSubmissionDraft item = AdaptiveSubmissionDrafts.newAdaptiveSubmissionDraft("x", "y");
        item.setScore(1391.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
