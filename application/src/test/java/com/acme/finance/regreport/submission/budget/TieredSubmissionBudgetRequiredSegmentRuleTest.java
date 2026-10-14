package com.acme.finance.regreport.submission.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredSubmissionBudgetRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        TieredSubmissionBudgetRequiredSegmentRule rule = new TieredSubmissionBudgetRequiredSegmentRule("tiered submission budget needs a value");
        TieredSubmissionBudget item = TieredSubmissionBudgets.newTieredSubmissionBudget("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
