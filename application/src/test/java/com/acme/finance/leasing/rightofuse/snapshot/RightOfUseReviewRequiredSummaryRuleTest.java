package com.acme.finance.leasing.rightofuse.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseReviewRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        RightOfUseReviewRequiredSummaryRule rule = new RightOfUseReviewRequiredSummaryRule("right of use review needs this field");
        RightOfUseReview item = RightOfUseReviews.newRightOfUseReview("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
