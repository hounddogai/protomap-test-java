package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictBankStatementDraftInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        StrictBankStatementDraftInterestRateRangeRule rule = new StrictBankStatementDraftInterestRateRangeRule(1.7, 1251.3);
        StrictBankStatementDraft item = StrictBankStatementDrafts.newStrictBankStatementDraft("x", "y");
        item.setInterestRate(1252.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
