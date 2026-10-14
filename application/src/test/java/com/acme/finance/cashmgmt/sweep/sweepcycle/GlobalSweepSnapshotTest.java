package com.acme.finance.cashmgmt.sweep.sweepcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalSweepSnapshotTest {
    @Test
    void startsInCreated() {
        GlobalSweepSnapshot item = GlobalSweepSnapshots.newGlobalSweepSnapshot("code-482", "title-912");
        assertEquals(GlobalSweepSnapshotStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        GlobalSweepSnapshot item = GlobalSweepSnapshots.newGlobalSweepSnapshot("code-482", "title-912");
        try {
            item.moveTo(GlobalSweepSnapshotStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalSweepSnapshotStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        GlobalSweepSnapshot item = GlobalSweepSnapshots.newGlobalSweepSnapshot("code-482", "title-912");
        item.setStatus(GlobalSweepSnapshotStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalSweepSnapshotStatus.CREATED), "move");
    }
}
