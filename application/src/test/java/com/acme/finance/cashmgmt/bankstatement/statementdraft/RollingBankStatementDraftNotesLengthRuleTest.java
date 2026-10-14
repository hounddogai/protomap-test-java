package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingBankStatementDraftNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        RollingBankStatementDraftNotesLengthRule rule = new RollingBankStatementDraftNotesLengthRule(64);
        RollingBankStatementDraft item = RollingBankStatementDrafts.newRollingBankStatementDraft("x", "y");
        item.setNotes("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
