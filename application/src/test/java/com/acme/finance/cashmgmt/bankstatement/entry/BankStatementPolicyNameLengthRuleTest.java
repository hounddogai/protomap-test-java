package com.acme.finance.cashmgmt.bankstatement.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementPolicyNameLengthRuleTest {
    @Test
    void flagsALongName() {
        BankStatementPolicyNameLengthRule rule = new BankStatementPolicyNameLengthRule(255);
        BankStatementPolicy item = BankStatementPolicies.newBankStatementPolicy("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
