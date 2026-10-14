package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementBundleAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        BankStatementBundleAmountRangeRule rule = new BankStatementBundleAmountRangeRule(1.7, 2354.1);
        BankStatementBundle item = BankStatementBundles.newBankStatementBundle("x", "y");
        item.setAmount(2355.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
