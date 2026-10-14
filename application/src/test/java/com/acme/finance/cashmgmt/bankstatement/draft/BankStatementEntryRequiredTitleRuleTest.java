package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementEntryRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        BankStatementEntryRequiredTitleRule rule = new BankStatementEntryRequiredTitleRule("bank statement entry needs a value");
        BankStatementEntry item = BankStatementEntries.newBankStatementEntry("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
