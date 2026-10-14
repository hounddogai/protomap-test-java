package com.acme.finance.leasing.amortization.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationBudgetRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        AmortizationBudgetRatioRangeRule rule = new AmortizationBudgetRatioRangeRule(4.1, 3587.0);
        AmortizationBudget item = AmortizationBudgets.newAmortizationBudget("x", "y");
        item.setRatio(3588.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
