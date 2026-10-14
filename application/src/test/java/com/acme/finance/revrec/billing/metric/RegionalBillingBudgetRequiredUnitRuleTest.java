package com.acme.finance.revrec.billing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalBillingBudgetRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        RegionalBillingBudgetRequiredUnitRule rule = new RegionalBillingBudgetRequiredUnitRule("regional billing budget needs a value");
        RegionalBillingBudget item = RegionalBillingBudgets.newRegionalBillingBudget("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
