package com.acme.finance.spendctl.purchasecard.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardBudgetCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PurchaseCardBudgetCodeLengthRule rule = new PurchaseCardBudgetCodeLengthRule(120);
        PurchaseCardBudget item = PurchaseCardBudgets.newPurchaseCardBudget("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
