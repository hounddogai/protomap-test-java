package com.acme.finance.cashmgmt.bankstatement.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementMilestoneRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        BankStatementMilestoneRequiredNotesRule rule = new BankStatementMilestoneRequiredNotesRule("bank statement milestone needs this field");
        BankStatementMilestone item = BankStatementMilestones.newBankStatementMilestone("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
