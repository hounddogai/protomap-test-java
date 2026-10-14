package com.acme.finance.cashmgmt.bankstatement.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementReviewBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        BankStatementReviewBudgetRangeRule rule = new BankStatementReviewBudgetRangeRule(8.2, 4782.7);
        BankStatementReview item = BankStatementReviews.newBankStatementReview("x", "y");
        item.setBudget(4784.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
