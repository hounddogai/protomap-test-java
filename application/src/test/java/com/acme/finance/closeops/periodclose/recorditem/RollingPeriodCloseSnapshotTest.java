package com.acme.finance.closeops.periodclose.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingPeriodCloseSnapshotTest {
    @Test
    void startsInNew() {
        RollingPeriodCloseSnapshot item = RollingPeriodCloseSnapshots.newRollingPeriodCloseSnapshot("code-765", "title-651");
        assertEquals(RollingPeriodCloseSnapshotStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        RollingPeriodCloseSnapshot item = RollingPeriodCloseSnapshots.newRollingPeriodCloseSnapshot("code-765", "title-651");
        try {
            item.moveTo(RollingPeriodCloseSnapshotStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingPeriodCloseSnapshotStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RollingPeriodCloseSnapshot item = RollingPeriodCloseSnapshots.newRollingPeriodCloseSnapshot("code-765", "title-651");
        item.setStatus(RollingPeriodCloseSnapshotStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingPeriodCloseSnapshotStatus.NEW), "move");
    }
}
