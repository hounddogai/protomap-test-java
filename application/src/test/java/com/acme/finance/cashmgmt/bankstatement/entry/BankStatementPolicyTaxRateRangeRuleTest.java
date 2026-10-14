package com.acme.finance.cashmgmt.bankstatement.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementPolicyTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        BankStatementPolicyTaxRateRangeRule rule = new BankStatementPolicyTaxRateRangeRule(3.1, 4121.3);
        BankStatementPolicy item = BankStatementPolicies.newBankStatementPolicy("x", "y");
        item.setTaxRate(4122.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
