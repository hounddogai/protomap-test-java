package com.acme.finance.leasing.amortization.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationBudgetMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        AmortizationBudgetMinimumRangeRule rule = new AmortizationBudgetMinimumRangeRule(9.0, 1455.1);
        AmortizationBudget item = AmortizationBudgets.newAmortizationBudget("x", "y");
        item.setMinimum(1456.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
