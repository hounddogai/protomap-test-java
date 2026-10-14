package com.acme.finance.taxops.taxlot.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotBudgetRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        TaxLotBudgetRequiredLabelRule rule = new TaxLotBudgetRequiredLabelRule("tax lot budget needs an entry");
        TaxLotBudget item = TaxLotBudgets.newTaxLotBudget("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
