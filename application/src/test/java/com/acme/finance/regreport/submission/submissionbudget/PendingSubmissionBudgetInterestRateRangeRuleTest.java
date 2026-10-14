package com.acme.finance.regreport.submission.submissionbudget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingSubmissionBudgetInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        PendingSubmissionBudgetInterestRateRangeRule rule = new PendingSubmissionBudgetInterestRateRangeRule(5.1, 2906.0);
        PendingSubmissionBudget item = PendingSubmissionBudgets.newPendingSubmissionBudget("x", "y");
        item.setInterestRate(2907.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
