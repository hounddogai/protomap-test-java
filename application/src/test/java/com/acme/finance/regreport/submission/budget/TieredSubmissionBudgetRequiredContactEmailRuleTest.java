package com.acme.finance.regreport.submission.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredSubmissionBudgetRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        TieredSubmissionBudgetRequiredContactEmailRule rule = new TieredSubmissionBudgetRequiredContactEmailRule("tiered submission budget needs this field");
        TieredSubmissionBudget item = TieredSubmissionBudgets.newTieredSubmissionBudget("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
