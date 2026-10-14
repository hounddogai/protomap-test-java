package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementTierCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BankStatementTierCodeLengthRule rule = new BankStatementTierCodeLengthRule(255);
        BankStatementTier item = BankStatementTiers.newBankStatementTier("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
