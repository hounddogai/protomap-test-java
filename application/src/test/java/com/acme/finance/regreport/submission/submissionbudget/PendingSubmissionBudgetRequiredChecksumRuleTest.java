package com.acme.finance.regreport.submission.submissionbudget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingSubmissionBudgetRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        PendingSubmissionBudgetRequiredChecksumRule rule = new PendingSubmissionBudgetRequiredChecksumRule("pending submission budget needs this field");
        PendingSubmissionBudget item = PendingSubmissionBudgets.newPendingSubmissionBudget("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
