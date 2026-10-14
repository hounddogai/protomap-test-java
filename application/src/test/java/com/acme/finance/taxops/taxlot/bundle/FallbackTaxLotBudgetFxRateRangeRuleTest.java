package com.acme.finance.taxops.taxlot.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackTaxLotBudgetFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        FallbackTaxLotBudgetFxRateRangeRule rule = new FallbackTaxLotBudgetFxRateRangeRule(7.4, 4662.6);
        FallbackTaxLotBudget item = FallbackTaxLotBudgets.newFallbackTaxLotBudget("x", "y");
        item.setFxRate(4664.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
