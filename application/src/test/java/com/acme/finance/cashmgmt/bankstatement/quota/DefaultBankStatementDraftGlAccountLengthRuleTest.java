package com.acme.finance.cashmgmt.bankstatement.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultBankStatementDraftGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        DefaultBankStatementDraftGlAccountLengthRule rule = new DefaultBankStatementDraftGlAccountLengthRule(255);
        DefaultBankStatementDraft item = DefaultBankStatementDrafts.newDefaultBankStatementDraft("x", "y");
        item.setGlAccount("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
