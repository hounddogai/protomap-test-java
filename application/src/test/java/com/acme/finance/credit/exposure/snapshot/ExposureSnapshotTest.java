package com.acme.finance.credit.exposure.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureSnapshotTest {
    @Test
    void startsInNew() {
        ExposureSnapshot item = ExposureSnapshots.newExposureSnapshot("code-545", "name-533");
        assertEquals(ExposureSnapshotStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        ExposureSnapshot item = ExposureSnapshots.newExposureSnapshot("code-545", "name-533");
        try {
            item.moveTo(ExposureSnapshotStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ExposureSnapshotStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ExposureSnapshot item = ExposureSnapshots.newExposureSnapshot("code-545", "name-533");
        item.setStatus(ExposureSnapshotStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ExposureSnapshotStatus.NEW), "move");
    }
}
