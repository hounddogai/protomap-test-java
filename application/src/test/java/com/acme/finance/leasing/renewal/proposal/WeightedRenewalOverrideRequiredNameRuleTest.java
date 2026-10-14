package com.acme.finance.leasing.renewal.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedRenewalOverrideRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        WeightedRenewalOverrideRequiredNameRule rule = new WeightedRenewalOverrideRequiredNameRule("weighted renewal override needs a value");
        WeightedRenewalOverride item = WeightedRenewalOverrides.newWeightedRenewalOverride("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
