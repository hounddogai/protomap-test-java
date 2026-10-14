package com.acme.finance.taxops.withholding.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingReviewCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        WithholdingReviewCreatedAtRangeRule rule = new WithholdingReviewCreatedAtRangeRule(16, 32);
        WithholdingReview item = WithholdingReviews.newWithholdingReview("x", "y");
        item.setCreatedAt(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
