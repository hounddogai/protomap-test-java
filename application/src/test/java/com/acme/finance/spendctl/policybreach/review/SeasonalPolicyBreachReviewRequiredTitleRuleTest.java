package com.acme.finance.spendctl.policybreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalPolicyBreachReviewRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        SeasonalPolicyBreachReviewRequiredTitleRule rule = new SeasonalPolicyBreachReviewRequiredTitleRule("seasonal policy breach review needs an entry");
        SeasonalPolicyBreachReview item = SeasonalPolicyBreachReviews.newSeasonalPolicyBreachReview("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
