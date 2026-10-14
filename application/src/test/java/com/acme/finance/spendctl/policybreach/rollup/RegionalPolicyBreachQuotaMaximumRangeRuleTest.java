package com.acme.finance.spendctl.policybreach.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalPolicyBreachQuotaMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        RegionalPolicyBreachQuotaMaximumRangeRule rule = new RegionalPolicyBreachQuotaMaximumRangeRule(5.9, 1670.2);
        RegionalPolicyBreachQuota item = RegionalPolicyBreachQuotas.newRegionalPolicyBreachQuota("x", "y");
        item.setMaximum(1671.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
