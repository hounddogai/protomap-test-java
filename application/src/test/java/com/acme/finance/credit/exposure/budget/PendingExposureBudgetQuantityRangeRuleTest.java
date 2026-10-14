package com.acme.finance.credit.exposure.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingExposureBudgetQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        PendingExposureBudgetQuantityRangeRule rule = new PendingExposureBudgetQuantityRangeRule(32, 64);
        PendingExposureBudget item = PendingExposureBudgets.newPendingExposureBudget("x", "y");
        item.setQuantity(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
