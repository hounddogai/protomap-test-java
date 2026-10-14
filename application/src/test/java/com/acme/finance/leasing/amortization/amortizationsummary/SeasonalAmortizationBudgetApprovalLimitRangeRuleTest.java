package com.acme.finance.leasing.amortization.amortizationsummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalAmortizationBudgetApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        SeasonalAmortizationBudgetApprovalLimitRangeRule rule = new SeasonalAmortizationBudgetApprovalLimitRangeRule(2.0, 891.5);
        SeasonalAmortizationBudget item = SeasonalAmortizationBudgets.newSeasonalAmortizationBudget("x", "y");
        item.setApprovalLimit(893.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
