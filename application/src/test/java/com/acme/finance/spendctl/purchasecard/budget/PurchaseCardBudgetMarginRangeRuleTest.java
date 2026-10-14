package com.acme.finance.spendctl.purchasecard.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardBudgetMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        PurchaseCardBudgetMarginRangeRule rule = new PurchaseCardBudgetMarginRangeRule(5.1, 1209.0);
        PurchaseCardBudget item = PurchaseCardBudgets.newPurchaseCardBudget("x", "y");
        item.setMargin(1210.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
