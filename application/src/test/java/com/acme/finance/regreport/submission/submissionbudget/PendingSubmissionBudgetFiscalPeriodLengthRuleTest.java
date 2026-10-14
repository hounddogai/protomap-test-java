package com.acme.finance.regreport.submission.submissionbudget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingSubmissionBudgetFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        PendingSubmissionBudgetFiscalPeriodLengthRule rule = new PendingSubmissionBudgetFiscalPeriodLengthRule(80);
        PendingSubmissionBudget item = PendingSubmissionBudgets.newPendingSubmissionBudget("x", "y");
        item.setFiscalPeriod("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
