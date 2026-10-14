package com.acme.finance.revrec.billing.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingBudgetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BillingBudgetRequiredCodeRule rule = new BillingBudgetRequiredCodeRule("billing budget needs a value");
        BillingBudget item = BillingBudgets.newBillingBudget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
