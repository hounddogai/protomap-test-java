package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementDraftRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        BankStatementDraftRequiredTitleRule rule = new BankStatementDraftRequiredTitleRule("bank statement draft needs an entry");
        BankStatementDraft item = BankStatementDrafts.newBankStatementDraft("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
