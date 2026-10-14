package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementPreferenceEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        BankStatementPreferenceEntityCodeLengthRule rule = new BankStatementPreferenceEntityCodeLengthRule(32);
        BankStatementPreference item = BankStatementPreferences.newBankStatementPreference("x", "y");
        item.setEntityCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
