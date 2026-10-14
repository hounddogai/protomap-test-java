package com.acme.finance.credit.creditline.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultCreditLineBudgetAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        DefaultCreditLineBudgetAmountRangeRule rule = new DefaultCreditLineBudgetAmountRangeRule(3.5, 2377.5);
        DefaultCreditLineBudget item = DefaultCreditLineBudgets.newDefaultCreditLineBudget("x", "y");
        item.setAmount(2379.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
