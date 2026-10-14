package com.acme.finance.leasing.remeasurement.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackRemeasurementSnapshotRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        FallbackRemeasurementSnapshotRequiredCountryRule rule = new FallbackRemeasurementSnapshotRequiredCountryRule("fallback remeasurement snapshot needs this field");
        FallbackRemeasurementSnapshot item = FallbackRemeasurementSnapshots.newFallbackRemeasurementSnapshot("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
