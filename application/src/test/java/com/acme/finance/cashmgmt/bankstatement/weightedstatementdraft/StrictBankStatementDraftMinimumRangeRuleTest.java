package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictBankStatementDraftMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        StrictBankStatementDraftMinimumRangeRule rule = new StrictBankStatementDraftMinimumRangeRule(4.9, 2055.5);
        StrictBankStatementDraft item = StrictBankStatementDrafts.newStrictBankStatementDraft("x", "y");
        item.setMinimum(2057.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
