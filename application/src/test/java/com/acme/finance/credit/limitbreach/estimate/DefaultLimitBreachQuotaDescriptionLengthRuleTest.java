package com.acme.finance.credit.limitbreach.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultLimitBreachQuotaDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        DefaultLimitBreachQuotaDescriptionLengthRule rule = new DefaultLimitBreachQuotaDescriptionLengthRule(3600);
        DefaultLimitBreachQuota item = DefaultLimitBreachQuotas.newDefaultLimitBreachQuota("x", "y");
        item.setDescription("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
