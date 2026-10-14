package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementPreferenceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BankStatementPreferenceRequiredCodeRule rule = new BankStatementPreferenceRequiredCodeRule("bank statement preference needs an entry");
        BankStatementPreference item = BankStatementPreferences.newBankStatementPreference("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
