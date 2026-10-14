package com.acme.finance.spendctl.purchasecard.cardquota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalPurchaseCardQuotaRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        GlobalPurchaseCardQuotaRequiredReviewerRule rule = new GlobalPurchaseCardQuotaRequiredReviewerRule("global purchase card quota needs an entry");
        GlobalPurchaseCardQuota item = GlobalPurchaseCardQuotas.newGlobalPurchaseCardQuota("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
