package com.acme.finance.taxops.withholding.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingReviewRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        WithholdingReviewRequiredOwnerIdRule rule = new WithholdingReviewRequiredOwnerIdRule("withholding review needs a value");
        WithholdingReview item = WithholdingReviews.newWithholdingReview("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
