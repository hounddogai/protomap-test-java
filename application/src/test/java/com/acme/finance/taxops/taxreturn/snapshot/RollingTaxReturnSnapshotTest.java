package com.acme.finance.taxops.taxreturn.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingTaxReturnSnapshotTest {
    @Test
    void startsInNew() {
        RollingTaxReturnSnapshot item = RollingTaxReturnSnapshots.newRollingTaxReturnSnapshot("code-244", "label-715");
        assertEquals(RollingTaxReturnSnapshotStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        RollingTaxReturnSnapshot item = RollingTaxReturnSnapshots.newRollingTaxReturnSnapshot("code-244", "label-715");
        try {
            item.moveTo(RollingTaxReturnSnapshotStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingTaxReturnSnapshotStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RollingTaxReturnSnapshot item = RollingTaxReturnSnapshots.newRollingTaxReturnSnapshot("code-244", "label-715");
        item.setStatus(RollingTaxReturnSnapshotStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingTaxReturnSnapshotStatus.NEW), "move");
    }
}
