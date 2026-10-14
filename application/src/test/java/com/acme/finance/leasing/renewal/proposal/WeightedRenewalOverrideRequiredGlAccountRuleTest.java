package com.acme.finance.leasing.renewal.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedRenewalOverrideRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        WeightedRenewalOverrideRequiredGlAccountRule rule = new WeightedRenewalOverrideRequiredGlAccountRule("weighted renewal override needs a value");
        WeightedRenewalOverride item = WeightedRenewalOverrides.newWeightedRenewalOverride("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
