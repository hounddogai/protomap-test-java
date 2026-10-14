package com.acme.finance.spendctl.receipt.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptBudgetExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        ReceiptBudgetExposureRangeRule rule = new ReceiptBudgetExposureRangeRule(6.1, 3606.7);
        ReceiptBudget item = ReceiptBudgets.newReceiptBudget("x", "y");
        item.setExposure(3608.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
