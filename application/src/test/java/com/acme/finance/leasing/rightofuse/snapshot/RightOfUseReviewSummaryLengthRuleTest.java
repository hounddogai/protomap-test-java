package com.acme.finance.leasing.rightofuse.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseReviewSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        RightOfUseReviewSummaryLengthRule rule = new RightOfUseReviewSummaryLengthRule(80);
        RightOfUseReview item = RightOfUseReviews.newRightOfUseReview("x", "y");
        item.setSummary("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
