package com.acme.finance.revrec.billing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalBillingBudgetCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RegionalBillingBudgetCodeLengthRule rule = new RegionalBillingBudgetCodeLengthRule(64);
        RegionalBillingBudget item = RegionalBillingBudgets.newRegionalBillingBudget("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
