package com.acme.finance.taxops.taxlot.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackTaxLotBudgetDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        FallbackTaxLotBudgetDescriptionLengthRule rule = new FallbackTaxLotBudgetDescriptionLengthRule(32);
        FallbackTaxLotBudget item = FallbackTaxLotBudgets.newFallbackTaxLotBudget("x", "y");
        item.setDescription("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
