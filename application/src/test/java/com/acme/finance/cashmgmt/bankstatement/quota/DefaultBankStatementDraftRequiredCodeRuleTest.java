package com.acme.finance.cashmgmt.bankstatement.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultBankStatementDraftRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DefaultBankStatementDraftRequiredCodeRule rule = new DefaultBankStatementDraftRequiredCodeRule("default bank statement draft needs this field");
        DefaultBankStatementDraft item = DefaultBankStatementDrafts.newDefaultBankStatementDraft("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
