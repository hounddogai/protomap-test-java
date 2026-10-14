package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementOverrideNameLengthRuleTest {
    @Test
    void flagsALongName() {
        BankStatementOverrideNameLengthRule rule = new BankStatementOverrideNameLengthRule(3600);
        BankStatementOverride item = BankStatementOverrides.newBankStatementOverride("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
