package com.acme.finance.revrec.deferral.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralSegmentRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        DeferralSegmentRequiredReviewerRule rule = new DeferralSegmentRequiredReviewerRule("deferral segment needs an entry");
        DeferralSegment item = DeferralSegments.newDeferralSegment("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
