package com.acme.finance.revrec.deferral.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingDeferralDraftScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        PendingDeferralDraftScoreRangeRule rule = new PendingDeferralDraftScoreRangeRule(5.4, 2490.1);
        PendingDeferralDraft item = PendingDeferralDrafts.newPendingDeferralDraft("x", "y");
        item.setScore(2491.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
