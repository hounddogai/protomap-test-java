package com.acme.finance.leasing.amortization.amortizationrule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyAmortizationBudgetRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        LegacyAmortizationBudgetRatioRangeRule rule = new LegacyAmortizationBudgetRatioRangeRule(9.1, 3902.3);
        LegacyAmortizationBudget item = LegacyAmortizationBudgets.newLegacyAmortizationBudget("x", "y");
        item.setRatio(3903.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
