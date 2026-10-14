package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementRuleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        BankStatementRuleLabelLengthRule rule = new BankStatementRuleLabelLengthRule(255);
        BankStatementRule item = BankStatementRules.newBankStatementRule("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
