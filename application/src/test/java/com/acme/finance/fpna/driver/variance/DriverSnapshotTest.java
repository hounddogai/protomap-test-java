package com.acme.finance.fpna.driver.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverSnapshotTest {
    @Test
    void startsInNew() {
        DriverSnapshot item = DriverSnapshots.newDriverSnapshot("code-85", "label-392");
        assertEquals(DriverSnapshotStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        DriverSnapshot item = DriverSnapshots.newDriverSnapshot("code-85", "label-392");
        try {
            item.moveTo(DriverSnapshotStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DriverSnapshotStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        DriverSnapshot item = DriverSnapshots.newDriverSnapshot("code-85", "label-392");
        item.setStatus(DriverSnapshotStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DriverSnapshotStatus.NEW), "move");
    }
}
