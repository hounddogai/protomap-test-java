package com.acme.finance.cashmgmt.bankstatement.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementTargetNameLengthRuleTest {
    @Test
    void flagsALongName() {
        BankStatementTargetNameLengthRule rule = new BankStatementTargetNameLengthRule(16);
        BankStatementTarget item = BankStatementTargets.newBankStatementTarget("x", "y");
        item.setName("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
