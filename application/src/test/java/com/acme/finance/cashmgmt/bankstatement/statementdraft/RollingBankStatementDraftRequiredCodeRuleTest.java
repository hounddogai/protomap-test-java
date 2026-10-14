package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingBankStatementDraftRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RollingBankStatementDraftRequiredCodeRule rule = new RollingBankStatementDraftRequiredCodeRule("rolling bank statement draft needs an entry");
        RollingBankStatementDraft item = RollingBankStatementDrafts.newRollingBankStatementDraft("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
