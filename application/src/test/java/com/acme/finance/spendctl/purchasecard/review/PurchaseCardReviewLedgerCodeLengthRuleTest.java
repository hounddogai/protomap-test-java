package com.acme.finance.spendctl.purchasecard.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardReviewLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        PurchaseCardReviewLedgerCodeLengthRule rule = new PurchaseCardReviewLedgerCodeLengthRule(64);
        PurchaseCardReview item = PurchaseCardReviews.newPurchaseCardReview("x", "y");
        item.setLedgerCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
