package com.acme.finance.spendctl.policybreach.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalPolicyBreachQuotaCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        RegionalPolicyBreachQuotaCategoryLengthRule rule = new RegionalPolicyBreachQuotaCategoryLengthRule(64);
        RegionalPolicyBreachQuota item = RegionalPolicyBreachQuotas.newRegionalPolicyBreachQuota("x", "y");
        item.setCategory("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
