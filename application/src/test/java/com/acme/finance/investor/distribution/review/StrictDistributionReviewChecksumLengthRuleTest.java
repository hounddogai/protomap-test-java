package com.acme.finance.investor.distribution.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictDistributionReviewChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        StrictDistributionReviewChecksumLengthRule rule = new StrictDistributionReviewChecksumLengthRule(64);
        StrictDistributionReview item = StrictDistributionReviews.newStrictDistributionReview("x", "y");
        item.setChecksum("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
