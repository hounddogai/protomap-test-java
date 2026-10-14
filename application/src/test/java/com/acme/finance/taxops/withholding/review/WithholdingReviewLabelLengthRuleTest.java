package com.acme.finance.taxops.withholding.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingReviewLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        WithholdingReviewLabelLengthRule rule = new WithholdingReviewLabelLengthRule(80);
        WithholdingReview item = WithholdingReviews.newWithholdingReview("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
