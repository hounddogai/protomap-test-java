package com.acme.finance.closeops.accrual.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualReviewRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        AccrualReviewRequiredTitleRule rule = new AccrualReviewRequiredTitleRule("accrual review needs an entry");
        AccrualReview item = AccrualReviews.newAccrualReview("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
