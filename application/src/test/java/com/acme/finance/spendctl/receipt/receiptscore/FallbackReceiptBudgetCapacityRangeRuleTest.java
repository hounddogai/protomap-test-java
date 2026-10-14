package com.acme.finance.spendctl.receipt.receiptscore;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackReceiptBudgetCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        FallbackReceiptBudgetCapacityRangeRule rule = new FallbackReceiptBudgetCapacityRangeRule(16, 80);
        FallbackReceiptBudget item = FallbackReceiptBudgets.newFallbackReceiptBudget("x", "y");
        item.setCapacity(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
