package com.acme.finance.leasing.remeasurement.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackRemeasurementSnapshotTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        FallbackRemeasurementSnapshotTenorDaysRangeRule rule = new FallbackRemeasurementSnapshotTenorDaysRangeRule(32, 64);
        FallbackRemeasurementSnapshot item = FallbackRemeasurementSnapshots.newFallbackRemeasurementSnapshot("x", "y");
        item.setTenorDays(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
