package com.acme.finance.taxops.withholding.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingReviewWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        WithholdingReviewWindowDaysRangeRule rule = new WithholdingReviewWindowDaysRangeRule(16, 1000);
        WithholdingReview item = WithholdingReviews.newWithholdingReview("x", "y");
        item.setWindowDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
