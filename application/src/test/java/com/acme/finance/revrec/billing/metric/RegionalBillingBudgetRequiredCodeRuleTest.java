package com.acme.finance.revrec.billing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalBillingBudgetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RegionalBillingBudgetRequiredCodeRule rule = new RegionalBillingBudgetRequiredCodeRule("regional billing budget needs a value");
        RegionalBillingBudget item = RegionalBillingBudgets.newRegionalBillingBudget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
