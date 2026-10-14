package com.acme.finance.cashmgmt.bankstatement.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementTargetFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        BankStatementTargetFiscalPeriodLengthRule rule = new BankStatementTargetFiscalPeriodLengthRule(3600);
        BankStatementTarget item = BankStatementTargets.newBankStatementTarget("x", "y");
        item.setFiscalPeriod("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
