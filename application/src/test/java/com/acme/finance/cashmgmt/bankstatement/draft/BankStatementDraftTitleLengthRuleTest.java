package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementDraftTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        BankStatementDraftTitleLengthRule rule = new BankStatementDraftTitleLengthRule(1000);
        BankStatementDraft item = BankStatementDrafts.newBankStatementDraft("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
