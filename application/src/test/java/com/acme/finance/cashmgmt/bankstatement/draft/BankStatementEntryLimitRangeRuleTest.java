package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementEntryLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        BankStatementEntryLimitRangeRule rule = new BankStatementEntryLimitRangeRule(32, 64);
        BankStatementEntry item = BankStatementEntries.newBankStatementEntry("x", "y");
        item.setLimit(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
