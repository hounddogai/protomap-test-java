package com.acme.finance.leasing.rightofuse.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseReviewRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RightOfUseReviewRequiredTitleRule rule = new RightOfUseReviewRequiredTitleRule("right of use review needs this field");
        RightOfUseReview item = RightOfUseReviews.newRightOfUseReview("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
