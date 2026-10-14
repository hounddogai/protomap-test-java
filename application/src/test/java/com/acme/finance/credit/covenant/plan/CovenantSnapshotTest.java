package com.acme.finance.credit.covenant.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantSnapshotTest {
    @Test
    void startsInNew() {
        CovenantSnapshot item = CovenantSnapshots.newCovenantSnapshot("code-87", "label-478");
        assertEquals(CovenantSnapshotStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        CovenantSnapshot item = CovenantSnapshots.newCovenantSnapshot("code-87", "label-478");
        try {
            item.moveTo(CovenantSnapshotStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CovenantSnapshotStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        CovenantSnapshot item = CovenantSnapshots.newCovenantSnapshot("code-87", "label-478");
        item.setStatus(CovenantSnapshotStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CovenantSnapshotStatus.NEW), "move");
    }
}
