package com.acme.finance.regreport.submission.submissionbudget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingSubmissionBudgetRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        PendingSubmissionBudgetRequiredFiscalPeriodRule rule = new PendingSubmissionBudgetRequiredFiscalPeriodRule("pending submission budget needs an entry");
        PendingSubmissionBudget item = PendingSubmissionBudgets.newPendingSubmissionBudget("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
