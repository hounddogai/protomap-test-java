package com.acme.finance.taxops.taxreturn.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnBudgetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TaxReturnBudgetRequiredCodeRule rule = new TaxReturnBudgetRequiredCodeRule("tax return budget needs an entry");
        TaxReturnBudget item = TaxReturnBudgets.newTaxReturnBudget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
