package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationReviewTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ReconciliationReviewTitleLengthRule rule = new ReconciliationReviewTitleLengthRule(80);
        ReconciliationReview item = ReconciliationReviews.newReconciliationReview("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
