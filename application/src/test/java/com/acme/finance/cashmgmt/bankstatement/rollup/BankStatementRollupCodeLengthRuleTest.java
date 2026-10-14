package com.acme.finance.cashmgmt.bankstatement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementRollupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BankStatementRollupCodeLengthRule rule = new BankStatementRollupCodeLengthRule(80);
        BankStatementRollup item = BankStatementRollups.newBankStatementRollup("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
