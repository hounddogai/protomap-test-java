package com.acme.finance.credit.limitbreach.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultLimitBreachQuotaRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        DefaultLimitBreachQuotaRequiredDescriptionRule rule = new DefaultLimitBreachQuotaRequiredDescriptionRule("default limit breach quota needs this field");
        DefaultLimitBreachQuota item = DefaultLimitBreachQuotas.newDefaultLimitBreachQuota("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
