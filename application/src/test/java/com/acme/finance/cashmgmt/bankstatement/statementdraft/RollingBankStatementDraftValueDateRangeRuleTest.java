package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingBankStatementDraftValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        RollingBankStatementDraftValueDateRangeRule rule = new RollingBankStatementDraftValueDateRangeRule(16, 120);
        RollingBankStatementDraft item = RollingBankStatementDrafts.newRollingBankStatementDraft("x", "y");
        item.setValueDate(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
