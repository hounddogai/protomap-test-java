package com.acme.finance.closeops.accrual.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualBudgetLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        AccrualBudgetLedgerCodeLengthRule rule = new AccrualBudgetLedgerCodeLengthRule(255);
        AccrualBudget item = AccrualBudgets.newAccrualBudget("x", "y");
        item.setLedgerCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
