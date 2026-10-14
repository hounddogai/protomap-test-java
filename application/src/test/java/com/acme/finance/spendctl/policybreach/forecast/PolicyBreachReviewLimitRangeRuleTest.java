package com.acme.finance.spendctl.policybreach.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachReviewLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        PolicyBreachReviewLimitRangeRule rule = new PolicyBreachReviewLimitRangeRule(255, 255);
        PolicyBreachReview item = PolicyBreachReviews.newPolicyBreachReview("x", "y");
        item.setLimit(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
