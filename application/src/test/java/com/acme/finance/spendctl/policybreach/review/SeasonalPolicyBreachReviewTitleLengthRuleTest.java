package com.acme.finance.spendctl.policybreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalPolicyBreachReviewTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        SeasonalPolicyBreachReviewTitleLengthRule rule = new SeasonalPolicyBreachReviewTitleLengthRule(64);
        SeasonalPolicyBreachReview item = SeasonalPolicyBreachReviews.newSeasonalPolicyBreachReview("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
