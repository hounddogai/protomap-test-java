package com.acme.finance.regreport.submission.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionBudgetRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        SubmissionBudgetRevisionRangeRule rule = new SubmissionBudgetRevisionRangeRule(3600, 86400);
        SubmissionBudget item = SubmissionBudgets.newSubmissionBudget("x", "y");
        item.setRevision(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
