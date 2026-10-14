package com.acme.finance.closeops.accrual.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualBudgetRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        AccrualBudgetRequiredLedgerCodeRule rule = new AccrualBudgetRequiredLedgerCodeRule("accrual budget needs this field");
        AccrualBudget item = AccrualBudgets.newAccrualBudget("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
