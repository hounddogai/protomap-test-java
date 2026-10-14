package com.acme.finance.regreport.submission.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionBudgetTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        SubmissionBudgetTitleLengthRule rule = new SubmissionBudgetTitleLengthRule(1000);
        SubmissionBudget item = SubmissionBudgets.newSubmissionBudget("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
