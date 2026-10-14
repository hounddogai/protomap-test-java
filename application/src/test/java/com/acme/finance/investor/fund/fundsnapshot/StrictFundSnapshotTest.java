package com.acme.finance.investor.fund.fundsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictFundSnapshotTest {
    @Test
    void startsInIdle() {
        StrictFundSnapshot item = StrictFundSnapshots.newStrictFundSnapshot("code-86", "title-863");
        assertEquals(StrictFundSnapshotStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        StrictFundSnapshot item = StrictFundSnapshots.newStrictFundSnapshot("code-86", "title-863");
        try {
            item.moveTo(StrictFundSnapshotStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictFundSnapshotStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        StrictFundSnapshot item = StrictFundSnapshots.newStrictFundSnapshot("code-86", "title-863");
        item.setStatus(StrictFundSnapshotStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictFundSnapshotStatus.IDLE), "move");
    }
}
