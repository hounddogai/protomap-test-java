package com.acme.finance.spendctl.receipt.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptReviewBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        ReceiptReviewBudgetRangeRule rule = new ReceiptReviewBudgetRangeRule(4.5, 1883.3);
        ReceiptReview item = ReceiptReviews.newReceiptReview("x", "y");
        item.setBudget(1884.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
