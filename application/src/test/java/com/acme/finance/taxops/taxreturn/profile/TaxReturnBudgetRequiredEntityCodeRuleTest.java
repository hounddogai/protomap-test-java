package com.acme.finance.taxops.taxreturn.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnBudgetRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        TaxReturnBudgetRequiredEntityCodeRule rule = new TaxReturnBudgetRequiredEntityCodeRule("tax return budget needs a value");
        TaxReturnBudget item = TaxReturnBudgets.newTaxReturnBudget("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
