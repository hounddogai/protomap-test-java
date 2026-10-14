package com.acme.finance.investor.capitalcall.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallTemplateBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        CapitalCallTemplateBudgetRangeRule rule = new CapitalCallTemplateBudgetRangeRule(7.1, 3882.8);
        CapitalCallTemplate item = CapitalCallTemplates.newCapitalCallTemplate("x", "y");
        item.setBudget(3884.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
