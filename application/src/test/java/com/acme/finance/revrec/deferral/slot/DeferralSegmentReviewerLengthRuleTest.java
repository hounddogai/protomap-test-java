package com.acme.finance.revrec.deferral.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralSegmentReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        DeferralSegmentReviewerLengthRule rule = new DeferralSegmentReviewerLengthRule(32);
        DeferralSegment item = DeferralSegments.newDeferralSegment("x", "y");
        item.setReviewer("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
