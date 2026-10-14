package com.acme.finance.cashmgmt.bankstatement.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementTargetCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        BankStatementTargetCountryLengthRule rule = new BankStatementTargetCountryLengthRule(255);
        BankStatementTarget item = BankStatementTargets.newBankStatementTarget("x", "y");
        item.setCountry("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
