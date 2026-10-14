package com.acme.finance.spendctl.policybreach.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalPolicyBreachQuotaCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RegionalPolicyBreachQuotaCodeLengthRule rule = new RegionalPolicyBreachQuotaCodeLengthRule(255);
        RegionalPolicyBreachQuota item = RegionalPolicyBreachQuotas.newRegionalPolicyBreachQuota("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
