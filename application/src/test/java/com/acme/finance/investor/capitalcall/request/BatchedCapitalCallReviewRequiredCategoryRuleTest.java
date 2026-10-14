package com.acme.finance.investor.capitalcall.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedCapitalCallReviewRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        BatchedCapitalCallReviewRequiredCategoryRule rule = new BatchedCapitalCallReviewRequiredCategoryRule("batched capital call review needs an entry");
        BatchedCapitalCallReview item = BatchedCapitalCallReviews.newBatchedCapitalCallReview("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
