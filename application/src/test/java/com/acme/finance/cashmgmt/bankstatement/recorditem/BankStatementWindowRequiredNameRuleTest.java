package com.acme.finance.cashmgmt.bankstatement.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementWindowRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        BankStatementWindowRequiredNameRule rule = new BankStatementWindowRequiredNameRule("bank statement window needs an entry");
        BankStatementWindow item = BankStatementWindows.newBankStatementWindow("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
