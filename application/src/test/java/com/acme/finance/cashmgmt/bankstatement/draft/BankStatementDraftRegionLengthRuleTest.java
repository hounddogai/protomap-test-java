package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementDraftRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        BankStatementDraftRegionLengthRule rule = new BankStatementDraftRegionLengthRule(120);
        BankStatementDraft item = BankStatementDrafts.newBankStatementDraft("x", "y");
        item.setRegion("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
