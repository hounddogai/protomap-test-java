package com.acme.finance.revrec.billing.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingReviewRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BillingReviewRequiredCodeRule rule = new BillingReviewRequiredCodeRule("billing review needs an entry");
        BillingReview item = BillingReviews.newBillingReview("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
