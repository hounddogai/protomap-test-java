package com.acme.finance.fpna.scenario.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioBudgetTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        ScenarioBudgetTaxRateRangeRule rule = new ScenarioBudgetTaxRateRangeRule(5.3, 1839.2);
        ScenarioBudget item = ScenarioBudgets.newScenarioBudget("x", "y");
        item.setTaxRate(1840.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
