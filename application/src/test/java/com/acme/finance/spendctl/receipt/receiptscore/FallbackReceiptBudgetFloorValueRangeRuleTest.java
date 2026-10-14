package com.acme.finance.spendctl.receipt.receiptscore;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackReceiptBudgetFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        FallbackReceiptBudgetFloorValueRangeRule rule = new FallbackReceiptBudgetFloorValueRangeRule(2.7, 4282.7);
        FallbackReceiptBudget item = FallbackReceiptBudgets.newFallbackReceiptBudget("x", "y");
        item.setFloorValue(4284.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
