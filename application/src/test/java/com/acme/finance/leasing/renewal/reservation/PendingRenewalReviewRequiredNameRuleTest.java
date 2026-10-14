package com.acme.finance.leasing.renewal.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingRenewalReviewRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PendingRenewalReviewRequiredNameRule rule = new PendingRenewalReviewRequiredNameRule("pending renewal review needs a value");
        PendingRenewalReview item = PendingRenewalReviews.newPendingRenewalReview("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
