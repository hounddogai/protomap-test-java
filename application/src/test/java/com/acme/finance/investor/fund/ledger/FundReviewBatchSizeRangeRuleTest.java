package com.acme.finance.investor.fund.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundReviewBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        FundReviewBatchSizeRangeRule rule = new FundReviewBatchSizeRangeRule(16, 255);
        FundReview item = FundReviews.newFundReview("x", "y");
        item.setBatchSize(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
