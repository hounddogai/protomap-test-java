package com.acme.finance.spendctl.approvalchain.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredApprovalChainReviewRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        TieredApprovalChainReviewRequiredLabelRule rule = new TieredApprovalChainReviewRequiredLabelRule("tiered approval chain review needs this field");
        TieredApprovalChainReview item = TieredApprovalChainReviews.newTieredApprovalChainReview("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
