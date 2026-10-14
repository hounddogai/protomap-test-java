package com.acme.finance.investor.capitalcall.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedCapitalCallReviewRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        BatchedCapitalCallReviewRequiredTitleRule rule = new BatchedCapitalCallReviewRequiredTitleRule("batched capital call review needs a value");
        BatchedCapitalCallReview item = BatchedCapitalCallReviews.newBatchedCapitalCallReview("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
