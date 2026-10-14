package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationReviewGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        ReconciliationReviewGlAccountLengthRule rule = new ReconciliationReviewGlAccountLengthRule(32);
        ReconciliationReview item = ReconciliationReviews.newReconciliationReview("x", "y");
        item.setGlAccount("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
