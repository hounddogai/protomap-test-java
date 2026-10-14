package com.acme.finance.credit.collateral.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralSnapshotTest {
    @Test
    void startsInPlanned() {
        CollateralSnapshot item = CollateralSnapshots.newCollateralSnapshot("code-302", "label-390");
        assertEquals(CollateralSnapshotStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        CollateralSnapshot item = CollateralSnapshots.newCollateralSnapshot("code-302", "label-390");
        try {
            item.moveTo(CollateralSnapshotStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CollateralSnapshotStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        CollateralSnapshot item = CollateralSnapshots.newCollateralSnapshot("code-302", "label-390");
        item.setStatus(CollateralSnapshotStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CollateralSnapshotStatus.PLANNED), "move");
    }
}
