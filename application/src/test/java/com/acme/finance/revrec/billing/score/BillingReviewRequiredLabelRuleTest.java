package com.acme.finance.revrec.billing.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingReviewRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        BillingReviewRequiredLabelRule rule = new BillingReviewRequiredLabelRule("billing review needs a value");
        BillingReview item = BillingReviews.newBillingReview("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
