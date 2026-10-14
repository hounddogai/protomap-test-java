package com.acme.finance.regreport.submission.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredSubmissionBudgetCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TieredSubmissionBudgetCodeLengthRule rule = new TieredSubmissionBudgetCodeLengthRule(3600);
        TieredSubmissionBudget item = TieredSubmissionBudgets.newTieredSubmissionBudget("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
