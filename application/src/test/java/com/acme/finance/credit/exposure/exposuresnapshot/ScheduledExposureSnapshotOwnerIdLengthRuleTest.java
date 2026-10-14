package com.acme.finance.credit.exposure.exposuresnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledExposureSnapshotOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        ScheduledExposureSnapshotOwnerIdLengthRule rule = new ScheduledExposureSnapshotOwnerIdLengthRule(86400);
        ScheduledExposureSnapshot item = ScheduledExposureSnapshots.newScheduledExposureSnapshot("x", "y");
        item.setOwnerId("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
