package com.acme.finance.regreport.submission.submissionbudget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingSubmissionBudgetCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PendingSubmissionBudgetCodeLengthRule rule = new PendingSubmissionBudgetCodeLengthRule(80);
        PendingSubmissionBudget item = PendingSubmissionBudgets.newPendingSubmissionBudget("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
