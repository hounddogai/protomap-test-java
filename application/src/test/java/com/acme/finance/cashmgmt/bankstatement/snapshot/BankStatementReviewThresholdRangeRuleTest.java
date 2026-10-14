package com.acme.finance.cashmgmt.bankstatement.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementReviewThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        BankStatementReviewThresholdRangeRule rule = new BankStatementReviewThresholdRangeRule(9.5, 1372.4);
        BankStatementReview item = BankStatementReviews.newBankStatementReview("x", "y");
        item.setThreshold(1373.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
