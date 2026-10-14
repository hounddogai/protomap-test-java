package com.acme.finance.leasing.renewal.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedRenewalOverrideRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WeightedRenewalOverrideRequiredCodeRule rule = new WeightedRenewalOverrideRequiredCodeRule("weighted renewal override needs this field");
        WeightedRenewalOverride item = WeightedRenewalOverrides.newWeightedRenewalOverride("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
