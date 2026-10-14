package com.acme.finance.cashmgmt.bankstatement.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementWindowNameLengthRuleTest {
    @Test
    void flagsALongName() {
        BankStatementWindowNameLengthRule rule = new BankStatementWindowNameLengthRule(80);
        BankStatementWindow item = BankStatementWindows.newBankStatementWindow("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
