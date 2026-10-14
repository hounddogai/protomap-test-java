package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingBankStatementDraftVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        RollingBankStatementDraftVersionRangeRule rule = new RollingBankStatementDraftVersionRangeRule(80, 3600);
        RollingBankStatementDraft item = RollingBankStatementDrafts.newRollingBankStatementDraft("x", "y");
        item.setVersion(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
