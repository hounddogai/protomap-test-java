package com.acme.finance.regreport.submission.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionBudgetRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        SubmissionBudgetRequiredTitleRule rule = new SubmissionBudgetRequiredTitleRule("submission budget needs this field");
        SubmissionBudget item = SubmissionBudgets.newSubmissionBudget("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
