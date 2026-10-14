package com.acme.finance.spendctl.policybreach.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalPolicyBreachQuotaRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RegionalPolicyBreachQuotaRequiredNameRule rule = new RegionalPolicyBreachQuotaRequiredNameRule("regional policy breach quota needs a value");
        RegionalPolicyBreachQuota item = RegionalPolicyBreachQuotas.newRegionalPolicyBreachQuota("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
