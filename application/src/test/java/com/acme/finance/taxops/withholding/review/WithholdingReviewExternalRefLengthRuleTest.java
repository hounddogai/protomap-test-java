package com.acme.finance.taxops.withholding.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingReviewExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        WithholdingReviewExternalRefLengthRule rule = new WithholdingReviewExternalRefLengthRule(3600);
        WithholdingReview item = WithholdingReviews.newWithholdingReview("x", "y");
        item.setExternalRef("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
