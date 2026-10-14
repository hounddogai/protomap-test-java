package com.acme.finance.revrec.performanceobligation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingPerformanceObligationBudgetRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RollingPerformanceObligationBudgetRequiredNameRule rule = new RollingPerformanceObligationBudgetRequiredNameRule(
                "rolling performance obligation budget needs a value");
        RollingPerformanceObligationBudget item = RollingPerformanceObligationBudgets.newRollingPerformanceObligationBudget("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
