package com.acme.finance.spendctl.purchasecard.cardquota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalPurchaseCardQuotaReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        GlobalPurchaseCardQuotaReviewerLengthRule rule = new GlobalPurchaseCardQuotaReviewerLengthRule(32);
        GlobalPurchaseCardQuota item = GlobalPurchaseCardQuotas.newGlobalPurchaseCardQuota("x", "y");
        item.setReviewer("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
