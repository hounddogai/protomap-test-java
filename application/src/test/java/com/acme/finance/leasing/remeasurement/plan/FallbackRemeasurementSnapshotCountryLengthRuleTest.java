package com.acme.finance.leasing.remeasurement.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackRemeasurementSnapshotCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        FallbackRemeasurementSnapshotCountryLengthRule rule = new FallbackRemeasurementSnapshotCountryLengthRule(80);
        FallbackRemeasurementSnapshot item = FallbackRemeasurementSnapshots.newFallbackRemeasurementSnapshot("x", "y");
        item.setCountry("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
