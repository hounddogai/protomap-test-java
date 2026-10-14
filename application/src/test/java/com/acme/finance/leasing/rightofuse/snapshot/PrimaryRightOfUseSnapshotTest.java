package com.acme.finance.leasing.rightofuse.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryRightOfUseSnapshotTest {
    @Test
    void startsInProposed() {
        PrimaryRightOfUseSnapshot item = PrimaryRightOfUseSnapshots.newPrimaryRightOfUseSnapshot("code-186", "name-333");
        assertEquals(PrimaryRightOfUseSnapshotStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        PrimaryRightOfUseSnapshot item = PrimaryRightOfUseSnapshots.newPrimaryRightOfUseSnapshot("code-186", "name-333");
        try {
            item.moveTo(PrimaryRightOfUseSnapshotStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryRightOfUseSnapshotStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PrimaryRightOfUseSnapshot item = PrimaryRightOfUseSnapshots.newPrimaryRightOfUseSnapshot("code-186", "name-333");
        item.setStatus(PrimaryRightOfUseSnapshotStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryRightOfUseSnapshotStatus.PROPOSED), "move");
    }
}
