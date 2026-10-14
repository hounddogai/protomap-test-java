package com.acme.finance.regreport.submission.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredSubmissionBudgetContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        TieredSubmissionBudgetContactEmailLengthRule rule = new TieredSubmissionBudgetContactEmailLengthRule(120);
        TieredSubmissionBudget item = TieredSubmissionBudgets.newTieredSubmissionBudget("x", "y");
        item.setContactEmail("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
