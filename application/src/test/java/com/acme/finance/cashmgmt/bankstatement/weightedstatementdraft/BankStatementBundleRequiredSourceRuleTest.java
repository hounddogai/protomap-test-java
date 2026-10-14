package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementBundleRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        BankStatementBundleRequiredSourceRule rule = new BankStatementBundleRequiredSourceRule("bank statement bundle needs this field");
        BankStatementBundle item = BankStatementBundles.newBankStatementBundle("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
