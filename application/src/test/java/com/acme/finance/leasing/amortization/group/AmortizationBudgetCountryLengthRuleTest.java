package com.acme.finance.leasing.amortization.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationBudgetCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        AmortizationBudgetCountryLengthRule rule = new AmortizationBudgetCountryLengthRule(255);
        AmortizationBudget item = AmortizationBudgets.newAmortizationBudget("x", "y");
        item.setCountry("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
