package com.acme.finance.regreport.submission.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionBudgetStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        SubmissionBudgetStartsAtRangeRule rule = new SubmissionBudgetStartsAtRangeRule(86400, 86400);
        SubmissionBudget item = SubmissionBudgets.newSubmissionBudget("x", "y");
        item.setStartsAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
