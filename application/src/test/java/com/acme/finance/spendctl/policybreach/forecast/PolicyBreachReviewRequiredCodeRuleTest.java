package com.acme.finance.spendctl.policybreach.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachReviewRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PolicyBreachReviewRequiredCodeRule rule = new PolicyBreachReviewRequiredCodeRule("policy breach review needs an entry");
        PolicyBreachReview item = PolicyBreachReviews.newPolicyBreachReview("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
