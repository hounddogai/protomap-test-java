package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementPreferenceRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        BankStatementPreferenceRateRangeRule rule = new BankStatementPreferenceRateRangeRule(5.1, 2741.4);
        BankStatementPreference item = BankStatementPreferences.newBankStatementPreference("x", "y");
        item.setRate(2742.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
