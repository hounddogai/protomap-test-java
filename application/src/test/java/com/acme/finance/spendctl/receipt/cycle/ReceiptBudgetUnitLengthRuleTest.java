package com.acme.finance.spendctl.receipt.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptBudgetUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        ReceiptBudgetUnitLengthRule rule = new ReceiptBudgetUnitLengthRule(3600);
        ReceiptBudget item = ReceiptBudgets.newReceiptBudget("x", "y");
        item.setUnit("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
