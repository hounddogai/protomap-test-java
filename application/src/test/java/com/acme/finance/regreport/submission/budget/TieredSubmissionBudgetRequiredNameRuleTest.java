package com.acme.finance.regreport.submission.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredSubmissionBudgetRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        TieredSubmissionBudgetRequiredNameRule rule = new TieredSubmissionBudgetRequiredNameRule("tiered submission budget needs an entry");
        TieredSubmissionBudget item = TieredSubmissionBudgets.newTieredSubmissionBudget("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
