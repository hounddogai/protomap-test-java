package com.acme.finance.spendctl.approvalchain.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredApprovalChainReviewAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        TieredApprovalChainReviewAmountRangeRule rule = new TieredApprovalChainReviewAmountRangeRule(2.1, 1199.4);
        TieredApprovalChainReview item = TieredApprovalChainReviews.newTieredApprovalChainReview("x", "y");
        item.setAmount(1200.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
