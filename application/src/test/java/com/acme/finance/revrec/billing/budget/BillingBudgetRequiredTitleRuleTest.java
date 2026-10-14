package com.acme.finance.revrec.billing.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingBudgetRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        BillingBudgetRequiredTitleRule rule = new BillingBudgetRequiredTitleRule("billing budget needs this field");
        BillingBudget item = BillingBudgets.newBillingBudget("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
