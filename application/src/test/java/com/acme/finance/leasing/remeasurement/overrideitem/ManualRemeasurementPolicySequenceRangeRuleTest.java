package com.acme.finance.leasing.remeasurement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualRemeasurementPolicySequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        ManualRemeasurementPolicySequenceRangeRule rule = new ManualRemeasurementPolicySequenceRangeRule(1000, 86400);
        ManualRemeasurementPolicy item = ManualRemeasurementPolicies.newManualRemeasurementPolicy("x", "y");
        item.setSequence(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
