package com.acme.finance.revrec.performanceobligation.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationSnapshotUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        PerformanceObligationSnapshotUpdatedAtRangeRule rule = new PerformanceObligationSnapshotUpdatedAtRangeRule(80, 1000);
        PerformanceObligationSnapshot item = PerformanceObligationSnapshots.newPerformanceObligationSnapshot("x", "y");
        item.setUpdatedAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
