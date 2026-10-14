package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementEstimateMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        BankStatementEstimateMarginRangeRule rule = new BankStatementEstimateMarginRangeRule(6.5, 3355.8);
        BankStatementEstimate item = BankStatementEstimates.newBankStatementEstimate("x", "y");
        item.setMargin(3357.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
