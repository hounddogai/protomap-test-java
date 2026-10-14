package com.acme.finance.cashmgmt.bankstatement.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementGroupSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        BankStatementGroupSourceLengthRule rule = new BankStatementGroupSourceLengthRule(16);
        BankStatementGroup item = BankStatementGroups.newBankStatementGroup("x", "y");
        item.setSource("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
