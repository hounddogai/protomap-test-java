package com.acme.finance.revrec.performanceobligation.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationSnapshotGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        PerformanceObligationSnapshotGraceDaysRangeRule rule = new PerformanceObligationSnapshotGraceDaysRangeRule(255, 3600);
        PerformanceObligationSnapshot item = PerformanceObligationSnapshots.newPerformanceObligationSnapshot("x", "y");
        item.setGraceDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
