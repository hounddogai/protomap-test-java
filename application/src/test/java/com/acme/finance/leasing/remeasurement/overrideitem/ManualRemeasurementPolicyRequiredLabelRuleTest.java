package com.acme.finance.leasing.remeasurement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualRemeasurementPolicyRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ManualRemeasurementPolicyRequiredLabelRule rule = new ManualRemeasurementPolicyRequiredLabelRule("manual remeasurement policy needs a value");
        ManualRemeasurementPolicy item = ManualRemeasurementPolicies.newManualRemeasurementPolicy("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
