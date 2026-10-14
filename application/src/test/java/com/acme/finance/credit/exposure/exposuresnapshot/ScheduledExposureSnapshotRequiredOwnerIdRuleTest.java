package com.acme.finance.credit.exposure.exposuresnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledExposureSnapshotRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        ScheduledExposureSnapshotRequiredOwnerIdRule rule = new ScheduledExposureSnapshotRequiredOwnerIdRule("scheduled exposure snapshot needs an entry");
        ScheduledExposureSnapshot item = ScheduledExposureSnapshots.newScheduledExposureSnapshot("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
