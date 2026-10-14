package com.acme.finance.spendctl.policybreach.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachReviewCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        PolicyBreachReviewCategoryLengthRule rule = new PolicyBreachReviewCategoryLengthRule(3600);
        PolicyBreachReview item = PolicyBreachReviews.newPolicyBreachReview("x", "y");
        item.setCategory("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
