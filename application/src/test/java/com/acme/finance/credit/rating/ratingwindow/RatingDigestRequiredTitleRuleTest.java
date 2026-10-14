package com.acme.finance.credit.rating.ratingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingDigestRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RatingDigestRequiredTitleRule rule = new RatingDigestRequiredTitleRule("rating digest needs an entry");
        RatingDigest item = RatingDigests.newRatingDigest("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
