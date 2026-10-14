package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementEntryMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        BankStatementEntryMarginRangeRule rule = new BankStatementEntryMarginRangeRule(3.4, 2833.3);
        BankStatementEntry item = BankStatementEntries.newBankStatementEntry("x", "y");
        item.setMargin(2834.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
