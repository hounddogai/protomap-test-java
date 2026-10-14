package com.acme.finance.cashmgmt.bankstatement.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementWindowCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BankStatementWindowCodeLengthRule rule = new BankStatementWindowCodeLengthRule(80);
        BankStatementWindow item = BankStatementWindows.newBankStatementWindow("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
