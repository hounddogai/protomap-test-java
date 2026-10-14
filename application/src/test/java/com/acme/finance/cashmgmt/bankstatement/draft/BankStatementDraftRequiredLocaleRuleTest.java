package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementDraftRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        BankStatementDraftRequiredLocaleRule rule = new BankStatementDraftRequiredLocaleRule("bank statement draft needs a value");
        BankStatementDraft item = BankStatementDrafts.newBankStatementDraft("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
