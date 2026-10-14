package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementBundleMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        BankStatementBundleMarginRangeRule rule = new BankStatementBundleMarginRangeRule(3.3, 2644.4);
        BankStatementBundle item = BankStatementBundles.newBankStatementBundle("x", "y");
        item.setMargin(2645.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
