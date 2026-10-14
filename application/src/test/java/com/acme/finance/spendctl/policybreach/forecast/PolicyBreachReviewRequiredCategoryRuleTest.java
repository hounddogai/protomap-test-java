package com.acme.finance.spendctl.policybreach.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachReviewRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        PolicyBreachReviewRequiredCategoryRule rule = new PolicyBreachReviewRequiredCategoryRule("policy breach review needs a value");
        PolicyBreachReview item = PolicyBreachReviews.newPolicyBreachReview("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
