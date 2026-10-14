package com.acme.finance.revrec.billing.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingBudgetCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BillingBudgetCodeLengthRule rule = new BillingBudgetCodeLengthRule(86400);
        BillingBudget item = BillingBudgets.newBillingBudget("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
