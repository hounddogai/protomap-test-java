package com.acme.finance.taxops.taxlot.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotBudgetRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        TaxLotBudgetRequiredDescriptionRule rule = new TaxLotBudgetRequiredDescriptionRule("tax lot budget needs a value");
        TaxLotBudget item = TaxLotBudgets.newTaxLotBudget("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
