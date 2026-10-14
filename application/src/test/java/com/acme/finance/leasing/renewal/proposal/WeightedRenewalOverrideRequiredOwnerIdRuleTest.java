package com.acme.finance.leasing.renewal.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedRenewalOverrideRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        WeightedRenewalOverrideRequiredOwnerIdRule rule = new WeightedRenewalOverrideRequiredOwnerIdRule("weighted renewal override needs this field");
        WeightedRenewalOverride item = WeightedRenewalOverrides.newWeightedRenewalOverride("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
