package com.acme.finance.investor.distribution.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictDistributionReviewRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictDistributionReviewRequiredCodeRule rule = new StrictDistributionReviewRequiredCodeRule("strict distribution review needs an entry");
        StrictDistributionReview item = StrictDistributionReviews.newStrictDistributionReview("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
