package com.acme.finance.cashmgmt.bankstatement.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementGroupLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        BankStatementGroupLabelLengthRule rule = new BankStatementGroupLabelLengthRule(120);
        BankStatementGroup item = BankStatementGroups.newBankStatementGroup("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
