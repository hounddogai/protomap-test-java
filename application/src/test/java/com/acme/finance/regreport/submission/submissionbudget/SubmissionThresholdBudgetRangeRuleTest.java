package com.acme.finance.regreport.submission.submissionbudget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionThresholdBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        SubmissionThresholdBudgetRangeRule rule = new SubmissionThresholdBudgetRangeRule(3.3, 3769.7);
        SubmissionThreshold item = SubmissionThresholds.newSubmissionThreshold("x", "y");
        item.setBudget(3771.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
