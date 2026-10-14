package com.acme.finance.leasing.remeasurement.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackRemeasurementSnapshotRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        FallbackRemeasurementSnapshotRequiredCounterpartyRule rule = new FallbackRemeasurementSnapshotRequiredCounterpartyRule(
                "fallback remeasurement snapshot needs this field");
        FallbackRemeasurementSnapshot item = FallbackRemeasurementSnapshots.newFallbackRemeasurementSnapshot("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
