package com.acme.finance.taxops.taxreturn.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnBudgetTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        TaxReturnBudgetTitleLengthRule rule = new TaxReturnBudgetTitleLengthRule(1000);
        TaxReturnBudget item = TaxReturnBudgets.newTaxReturnBudget("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
