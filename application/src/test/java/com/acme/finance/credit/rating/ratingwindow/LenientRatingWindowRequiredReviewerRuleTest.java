package com.acme.finance.credit.rating.ratingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientRatingWindowRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        LenientRatingWindowRequiredReviewerRule rule = new LenientRatingWindowRequiredReviewerRule("lenient rating window needs an entry");
        LenientRatingWindow item = LenientRatingWindows.newLenientRatingWindow("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
