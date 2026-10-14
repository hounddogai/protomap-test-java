package com.acme.finance.investor.distribution.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictDistributionReviewRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        StrictDistributionReviewRequiredChecksumRule rule = new StrictDistributionReviewRequiredChecksumRule("strict distribution review needs this field");
        StrictDistributionReview item = StrictDistributionReviews.newStrictDistributionReview("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
