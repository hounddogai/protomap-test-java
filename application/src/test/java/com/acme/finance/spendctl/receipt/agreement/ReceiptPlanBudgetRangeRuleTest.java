package com.acme.finance.spendctl.receipt.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptPlanBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        ReceiptPlanBudgetRangeRule rule = new ReceiptPlanBudgetRangeRule(6.4, 389.0);
        ReceiptPlan item = ReceiptPlans.newReceiptPlan("x", "y");
        item.setBudget(390.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
