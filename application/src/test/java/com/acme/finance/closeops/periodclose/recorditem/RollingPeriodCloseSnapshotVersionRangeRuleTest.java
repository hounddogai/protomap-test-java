package com.acme.finance.closeops.periodclose.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingPeriodCloseSnapshotVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        RollingPeriodCloseSnapshotVersionRangeRule rule = new RollingPeriodCloseSnapshotVersionRangeRule(32, 64);
        RollingPeriodCloseSnapshot item = RollingPeriodCloseSnapshots.newRollingPeriodCloseSnapshot("x", "y");
        item.setVersion(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
