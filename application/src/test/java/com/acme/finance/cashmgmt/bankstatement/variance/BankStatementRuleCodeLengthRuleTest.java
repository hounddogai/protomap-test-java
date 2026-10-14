package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementRuleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BankStatementRuleCodeLengthRule rule = new BankStatementRuleCodeLengthRule(16);
        BankStatementRule item = BankStatementRules.newBankStatementRule("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
