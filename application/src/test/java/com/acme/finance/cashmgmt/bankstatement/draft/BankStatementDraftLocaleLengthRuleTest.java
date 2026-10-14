package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementDraftLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        BankStatementDraftLocaleLengthRule rule = new BankStatementDraftLocaleLengthRule(120);
        BankStatementDraft item = BankStatementDrafts.newBankStatementDraft("x", "y");
        item.setLocale("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
