package com.acme.finance.closeops.periodclose.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingPeriodCloseSnapshotExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        RollingPeriodCloseSnapshotExposureRangeRule rule = new RollingPeriodCloseSnapshotExposureRangeRule(4.5, 2708.8);
        RollingPeriodCloseSnapshot item = RollingPeriodCloseSnapshots.newRollingPeriodCloseSnapshot("x", "y");
        item.setExposure(2710.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
