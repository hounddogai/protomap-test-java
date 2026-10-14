package com.acme.finance.cashmgmt.bankstatement.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementMilestoneNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        BankStatementMilestoneNotesLengthRule rule = new BankStatementMilestoneNotesLengthRule(3600);
        BankStatementMilestone item = BankStatementMilestones.newBankStatementMilestone("x", "y");
        item.setNotes("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
