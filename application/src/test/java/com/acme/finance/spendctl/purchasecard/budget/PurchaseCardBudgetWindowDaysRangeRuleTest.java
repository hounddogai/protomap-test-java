package com.acme.finance.spendctl.purchasecard.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardBudgetWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        PurchaseCardBudgetWindowDaysRangeRule rule = new PurchaseCardBudgetWindowDaysRangeRule(16, 64);
        PurchaseCardBudget item = PurchaseCardBudgets.newPurchaseCardBudget("x", "y");
        item.setWindowDays(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
