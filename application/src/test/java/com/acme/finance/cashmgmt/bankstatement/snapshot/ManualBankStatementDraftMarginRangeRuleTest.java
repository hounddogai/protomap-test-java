package com.acme.finance.cashmgmt.bankstatement.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualBankStatementDraftMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        ManualBankStatementDraftMarginRangeRule rule = new ManualBankStatementDraftMarginRangeRule(8.6, 2917.4);
        ManualBankStatementDraft item = ManualBankStatementDrafts.newManualBankStatementDraft("x", "y");
        item.setMargin(2918.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
