package com.acme.finance.credit.rating.ratingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientRatingWindowReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        LenientRatingWindowReviewerLengthRule rule = new LenientRatingWindowReviewerLengthRule(3600);
        LenientRatingWindow item = LenientRatingWindows.newLenientRatingWindow("x", "y");
        item.setReviewer("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
