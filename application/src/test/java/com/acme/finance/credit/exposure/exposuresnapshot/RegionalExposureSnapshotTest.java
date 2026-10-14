package com.acme.finance.credit.exposure.exposuresnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalExposureSnapshotTest {
    @Test
    void startsInOpen() {
        RegionalExposureSnapshot item = RegionalExposureSnapshots.newRegionalExposureSnapshot("code-710", "label-65");
        assertEquals(RegionalExposureSnapshotStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        RegionalExposureSnapshot item = RegionalExposureSnapshots.newRegionalExposureSnapshot("code-710", "label-65");
        try {
            item.moveTo(RegionalExposureSnapshotStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalExposureSnapshotStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RegionalExposureSnapshot item = RegionalExposureSnapshots.newRegionalExposureSnapshot("code-710", "label-65");
        item.setStatus(RegionalExposureSnapshotStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalExposureSnapshotStatus.OPEN), "move");
    }
}
