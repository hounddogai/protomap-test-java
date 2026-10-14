package com.acme.finance.spendctl.receipt.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptBudgetLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ReceiptBudgetLabelLengthRule rule = new ReceiptBudgetLabelLengthRule(86400);
        ReceiptBudget item = ReceiptBudgets.newReceiptBudget("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
