package com.acme.finance.regreport.submission.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveSubmissionDraftAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        AdaptiveSubmissionDraftAmountRangeRule rule = new AdaptiveSubmissionDraftAmountRangeRule(7.8, 262.8);
        AdaptiveSubmissionDraft item = AdaptiveSubmissionDrafts.newAdaptiveSubmissionDraft("x", "y");
        item.setAmount(264.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
