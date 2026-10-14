package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachReviewRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        LimitBreachReviewRequiredEntityCodeRule rule = new LimitBreachReviewRequiredEntityCodeRule("limit breach review needs a value");
        LimitBreachReview item = LimitBreachReviews.newLimitBreachReview("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
