package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementPreferenceRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        BankStatementPreferenceRequiredLabelRule rule = new BankStatementPreferenceRequiredLabelRule("bank statement preference needs this field");
        BankStatementPreference item = BankStatementPreferences.newBankStatementPreference("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
