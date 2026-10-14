package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalAssignmentBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        JournalAssignmentBudgetRangeRule rule = new JournalAssignmentBudgetRangeRule(4.0, 109.8);
        JournalAssignment item = JournalAssignments.newJournalAssignment("x", "y");
        item.setBudget(111.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
