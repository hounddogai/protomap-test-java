package com.acme.finance.spendctl.policybreach.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalPolicyBreachQuotaRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        RegionalPolicyBreachQuotaRequiredCategoryRule rule = new RegionalPolicyBreachQuotaRequiredCategoryRule("regional policy breach quota needs this field");
        RegionalPolicyBreachQuota item = RegionalPolicyBreachQuotas.newRegionalPolicyBreachQuota("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
