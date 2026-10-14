package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementPreferenceCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        BankStatementPreferenceCapacityRangeRule rule = new BankStatementPreferenceCapacityRangeRule(16, 255);
        BankStatementPreference item = BankStatementPreferences.newBankStatementPreference("x", "y");
        item.setCapacity(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
