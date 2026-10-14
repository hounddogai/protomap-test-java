package com.acme.finance.leasing.remeasurement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualRemeasurementPolicyRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        ManualRemeasurementPolicyRequiredLedgerCodeRule rule = new ManualRemeasurementPolicyRequiredLedgerCodeRule("manual remeasurement policy needs this field");
        ManualRemeasurementPolicy item = ManualRemeasurementPolicies.newManualRemeasurementPolicy("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
