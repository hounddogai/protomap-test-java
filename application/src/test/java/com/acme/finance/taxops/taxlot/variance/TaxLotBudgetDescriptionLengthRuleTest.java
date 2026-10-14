package com.acme.finance.taxops.taxlot.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotBudgetDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        TaxLotBudgetDescriptionLengthRule rule = new TaxLotBudgetDescriptionLengthRule(32);
        TaxLotBudget item = TaxLotBudgets.newTaxLotBudget("x", "y");
        item.setDescription("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
