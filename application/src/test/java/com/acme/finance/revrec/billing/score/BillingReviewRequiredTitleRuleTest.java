package com.acme.finance.revrec.billing.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingReviewRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        BillingReviewRequiredTitleRule rule = new BillingReviewRequiredTitleRule("billing review needs a value");
        BillingReview item = BillingReviews.newBillingReview("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
