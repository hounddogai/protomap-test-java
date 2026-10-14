package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingBankStatementDraftRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RollingBankStatementDraftRequiredNameRule rule = new RollingBankStatementDraftRequiredNameRule("rolling bank statement draft needs a value");
        RollingBankStatementDraft item = RollingBankStatementDrafts.newRollingBankStatementDraft("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
