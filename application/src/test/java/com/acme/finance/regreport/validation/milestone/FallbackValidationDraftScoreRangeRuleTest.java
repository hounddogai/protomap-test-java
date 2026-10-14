package com.acme.finance.regreport.validation.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackValidationDraftScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        FallbackValidationDraftScoreRangeRule rule = new FallbackValidationDraftScoreRangeRule(7.5, 3916.0);
        FallbackValidationDraft item = FallbackValidationDrafts.newFallbackValidationDraft("x", "y");
        item.setScore(3917.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
