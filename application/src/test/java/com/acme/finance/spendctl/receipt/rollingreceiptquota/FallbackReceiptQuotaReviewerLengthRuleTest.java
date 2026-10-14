package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackReceiptQuotaReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        FallbackReceiptQuotaReviewerLengthRule rule = new FallbackReceiptQuotaReviewerLengthRule(120);
        FallbackReceiptQuota item = FallbackReceiptQuotas.newFallbackReceiptQuota("x", "y");
        item.setReviewer("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
