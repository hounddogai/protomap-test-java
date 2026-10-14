package com.acme.finance.revrec.schedule.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleSnapshotTest {
    @Test
    void startsInIdle() {
        ScheduleSnapshot item = ScheduleSnapshots.newScheduleSnapshot("code-271", "name-209");
        assertEquals(ScheduleSnapshotStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        ScheduleSnapshot item = ScheduleSnapshots.newScheduleSnapshot("code-271", "name-209");
        try {
            item.moveTo(ScheduleSnapshotStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduleSnapshotStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ScheduleSnapshot item = ScheduleSnapshots.newScheduleSnapshot("code-271", "name-209");
        item.setStatus(ScheduleSnapshotStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduleSnapshotStatus.IDLE), "move");
    }
}
