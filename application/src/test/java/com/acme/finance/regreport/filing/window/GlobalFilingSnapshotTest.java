package com.acme.finance.regreport.filing.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalFilingSnapshotTest {
    @Test
    void startsInProposed() {
        GlobalFilingSnapshot item = GlobalFilingSnapshots.newGlobalFilingSnapshot("code-106", "title-173");
        assertEquals(GlobalFilingSnapshotStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        GlobalFilingSnapshot item = GlobalFilingSnapshots.newGlobalFilingSnapshot("code-106", "title-173");
        try {
            item.moveTo(GlobalFilingSnapshotStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalFilingSnapshotStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        GlobalFilingSnapshot item = GlobalFilingSnapshots.newGlobalFilingSnapshot("code-106", "title-173");
        item.setStatus(GlobalFilingSnapshotStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalFilingSnapshotStatus.PROPOSED), "move");
    }
}
