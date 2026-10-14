package com.acme.finance.spendctl.approvalchain.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredApprovalChainReviewWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        TieredApprovalChainReviewWeightRangeRule rule = new TieredApprovalChainReviewWeightRangeRule(1.6, 3684.1);
        TieredApprovalChainReview item = TieredApprovalChainReviews.newTieredApprovalChainReview("x", "y");
        item.setWeight(3685.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
