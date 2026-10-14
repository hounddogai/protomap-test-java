package com.acme.finance.leasing.remeasurement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementPreferenceRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        RemeasurementPreferenceRequiredLedgerCodeRule rule = new RemeasurementPreferenceRequiredLedgerCodeRule("remeasurement preference needs this field");
        RemeasurementPreference item = RemeasurementPreferences.newRemeasurementPreference("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
