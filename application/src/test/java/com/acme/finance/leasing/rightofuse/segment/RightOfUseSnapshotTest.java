package com.acme.finance.leasing.rightofuse.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseSnapshotTest {
    @Test
    void startsInProposed() {
        RightOfUseSnapshot item = RightOfUseSnapshots.newRightOfUseSnapshot("code-168", "name-709");
        assertEquals(RightOfUseSnapshotStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        RightOfUseSnapshot item = RightOfUseSnapshots.newRightOfUseSnapshot("code-168", "name-709");
        try {
            item.moveTo(RightOfUseSnapshotStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RightOfUseSnapshotStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RightOfUseSnapshot item = RightOfUseSnapshots.newRightOfUseSnapshot("code-168", "name-709");
        item.setStatus(RightOfUseSnapshotStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RightOfUseSnapshotStatus.PROPOSED), "move");
    }
}
