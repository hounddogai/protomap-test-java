package com.acme.finance.closeops.accrual.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualReviewRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        AccrualReviewRequiredExternalRefRule rule = new AccrualReviewRequiredExternalRefRule("accrual review needs a value");
        AccrualReview item = AccrualReviews.newAccrualReview("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
