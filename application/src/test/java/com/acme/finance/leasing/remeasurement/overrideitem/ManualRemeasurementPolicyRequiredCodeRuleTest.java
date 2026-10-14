package com.acme.finance.leasing.remeasurement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualRemeasurementPolicyRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ManualRemeasurementPolicyRequiredCodeRule rule = new ManualRemeasurementPolicyRequiredCodeRule("manual remeasurement policy needs this field");
        ManualRemeasurementPolicy item = ManualRemeasurementPolicies.newManualRemeasurementPolicy("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
