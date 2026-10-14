package com.acme.finance.cashmgmt.bankstatement.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementMilestoneRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        BankStatementMilestoneRequiredLocaleRule rule = new BankStatementMilestoneRequiredLocaleRule("bank statement milestone needs an entry");
        BankStatementMilestone item = BankStatementMilestones.newBankStatementMilestone("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
