package com.acme.finance.taxops.taxlot.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackTaxLotBudgetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackTaxLotBudgetRequiredCodeRule rule = new FallbackTaxLotBudgetRequiredCodeRule("fallback tax lot budget needs this field");
        FallbackTaxLotBudget item = FallbackTaxLotBudgets.newFallbackTaxLotBudget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
