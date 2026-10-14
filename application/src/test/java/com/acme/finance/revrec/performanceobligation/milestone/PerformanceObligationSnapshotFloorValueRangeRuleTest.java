package com.acme.finance.revrec.performanceobligation.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationSnapshotFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        PerformanceObligationSnapshotFloorValueRangeRule rule = new PerformanceObligationSnapshotFloorValueRangeRule(6.0, 1159.2);
        PerformanceObligationSnapshot item = PerformanceObligationSnapshots.newPerformanceObligationSnapshot("x", "y");
        item.setFloorValue(1160.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
