package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementEstimateMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        BankStatementEstimateMinimumRangeRule rule = new BankStatementEstimateMinimumRangeRule(8.5, 115.3);
        BankStatementEstimate item = BankStatementEstimates.newBankStatementEstimate("x", "y");
        item.setMinimum(116.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
