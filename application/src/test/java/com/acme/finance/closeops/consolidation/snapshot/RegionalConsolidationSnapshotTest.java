package com.acme.finance.closeops.consolidation.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalConsolidationSnapshotTest {
    @Test
    void startsInProposed() {
        RegionalConsolidationSnapshot item = RegionalConsolidationSnapshots.newRegionalConsolidationSnapshot("code-172", "name-651");
        assertEquals(RegionalConsolidationSnapshotStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        RegionalConsolidationSnapshot item = RegionalConsolidationSnapshots.newRegionalConsolidationSnapshot("code-172", "name-651");
        try {
            item.moveTo(RegionalConsolidationSnapshotStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalConsolidationSnapshotStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RegionalConsolidationSnapshot item = RegionalConsolidationSnapshots.newRegionalConsolidationSnapshot("code-172", "name-651");
        item.setStatus(RegionalConsolidationSnapshotStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalConsolidationSnapshotStatus.PROPOSED), "move");
    }
}
