package com.acme.finance.taxops.withholding.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalWithholdingSnapshotTest {
    @Test
    void startsInIdle() {
        SeasonalWithholdingSnapshot item = SeasonalWithholdingSnapshots.newSeasonalWithholdingSnapshot("code-254", "title-9");
        assertEquals(SeasonalWithholdingSnapshotStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        SeasonalWithholdingSnapshot item = SeasonalWithholdingSnapshots.newSeasonalWithholdingSnapshot("code-254", "title-9");
        try {
            item.moveTo(SeasonalWithholdingSnapshotStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalWithholdingSnapshotStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        SeasonalWithholdingSnapshot item = SeasonalWithholdingSnapshots.newSeasonalWithholdingSnapshot("code-254", "title-9");
        item.setStatus(SeasonalWithholdingSnapshotStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalWithholdingSnapshotStatus.IDLE), "move");
    }
}
