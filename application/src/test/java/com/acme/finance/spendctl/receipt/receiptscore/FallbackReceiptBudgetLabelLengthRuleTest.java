package com.acme.finance.spendctl.receipt.receiptscore;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackReceiptBudgetLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        FallbackReceiptBudgetLabelLengthRule rule = new FallbackReceiptBudgetLabelLengthRule(86400);
        FallbackReceiptBudget item = FallbackReceiptBudgets.newFallbackReceiptBudget("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
