package com.acme.finance.credit.exposure.exposuresnapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledExposureSnapshotUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        ScheduledExposureSnapshotUpdatedAtRangeRule rule = new ScheduledExposureSnapshotUpdatedAtRangeRule(32, 86400);
        ScheduledExposureSnapshot item = ScheduledExposureSnapshots.newScheduledExposureSnapshot("x", "y");
        item.setUpdatedAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
