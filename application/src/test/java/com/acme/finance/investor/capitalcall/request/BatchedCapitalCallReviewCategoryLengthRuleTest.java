package com.acme.finance.investor.capitalcall.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedCapitalCallReviewCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        BatchedCapitalCallReviewCategoryLengthRule rule = new BatchedCapitalCallReviewCategoryLengthRule(32);
        BatchedCapitalCallReview item = BatchedCapitalCallReviews.newBatchedCapitalCallReview("x", "y");
        item.setCategory("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
