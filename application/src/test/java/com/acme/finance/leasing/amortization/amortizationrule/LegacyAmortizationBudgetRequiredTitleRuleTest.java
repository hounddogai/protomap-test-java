package com.acme.finance.leasing.amortization.amortizationrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyAmortizationBudgetRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        LegacyAmortizationBudgetRequiredTitleRule rule = new LegacyAmortizationBudgetRequiredTitleRule("legacy amortization budget needs a value");
        LegacyAmortizationBudget item = LegacyAmortizationBudgets.newLegacyAmortizationBudget("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
