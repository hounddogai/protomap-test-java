package com.acme.finance.regreport.submission.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionBudgetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SubmissionBudgetRequiredCodeRule rule = new SubmissionBudgetRequiredCodeRule("submission budget needs this field");
        SubmissionBudget item = SubmissionBudgets.newSubmissionBudget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
