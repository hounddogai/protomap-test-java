package com.acme.finance.credit.exposure.exposuresnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledExposureSnapshotTest {
    @Test
    void startsInCreated() {
        ScheduledExposureSnapshot item = ScheduledExposureSnapshots.newScheduledExposureSnapshot("code-810", "title-226");
        assertEquals(ScheduledExposureSnapshotStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        ScheduledExposureSnapshot item = ScheduledExposureSnapshots.newScheduledExposureSnapshot("code-810", "title-226");
        try {
            item.moveTo(ScheduledExposureSnapshotStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledExposureSnapshotStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ScheduledExposureSnapshot item = ScheduledExposureSnapshots.newScheduledExposureSnapshot("code-810", "title-226");
        item.setStatus(ScheduledExposureSnapshotStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledExposureSnapshotStatus.CREATED), "move");
    }
}
