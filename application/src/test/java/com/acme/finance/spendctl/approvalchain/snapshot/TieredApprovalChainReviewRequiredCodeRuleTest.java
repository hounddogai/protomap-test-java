package com.acme.finance.spendctl.approvalchain.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredApprovalChainReviewRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TieredApprovalChainReviewRequiredCodeRule rule = new TieredApprovalChainReviewRequiredCodeRule("tiered approval chain review needs an entry");
        TieredApprovalChainReview item = TieredApprovalChainReviews.newTieredApprovalChainReview("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
