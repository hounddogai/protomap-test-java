package com.acme.finance.credit.creditline.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultCreditLineBudgetRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        DefaultCreditLineBudgetRequiredNameRule rule = new DefaultCreditLineBudgetRequiredNameRule("default credit line budget needs this field");
        DefaultCreditLineBudget item = DefaultCreditLineBudgets.newDefaultCreditLineBudget("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
