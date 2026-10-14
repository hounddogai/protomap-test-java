package com.acme.finance.cashmgmt.bankstatement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementRollupLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        BankStatementRollupLabelLengthRule rule = new BankStatementRollupLabelLengthRule(64);
        BankStatementRollup item = BankStatementRollups.newBankStatementRollup("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
