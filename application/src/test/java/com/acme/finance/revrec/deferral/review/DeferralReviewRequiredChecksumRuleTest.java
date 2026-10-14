package com.acme.finance.revrec.deferral.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralReviewRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        DeferralReviewRequiredChecksumRule rule = new DeferralReviewRequiredChecksumRule("deferral review needs a value");
        DeferralReview item = DeferralReviews.newDeferralReview("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
