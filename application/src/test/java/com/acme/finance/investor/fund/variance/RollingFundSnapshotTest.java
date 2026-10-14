package com.acme.finance.investor.fund.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingFundSnapshotTest {
    @Test
    void startsInPlanned() {
        RollingFundSnapshot item = RollingFundSnapshots.newRollingFundSnapshot("code-292", "name-382");
        assertEquals(RollingFundSnapshotStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        RollingFundSnapshot item = RollingFundSnapshots.newRollingFundSnapshot("code-292", "name-382");
        try {
            item.moveTo(RollingFundSnapshotStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingFundSnapshotStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        RollingFundSnapshot item = RollingFundSnapshots.newRollingFundSnapshot("code-292", "name-382");
        item.setStatus(RollingFundSnapshotStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingFundSnapshotStatus.PLANNED), "move");
    }
}
