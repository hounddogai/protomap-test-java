package com.acme.finance.leasing.remeasurement.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackRemeasurementSnapshotTest {
    @Test
    void startsInIdle() {
        FallbackRemeasurementSnapshot item = FallbackRemeasurementSnapshots.newFallbackRemeasurementSnapshot("code-103", "title-796");
        assertEquals(FallbackRemeasurementSnapshotStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        FallbackRemeasurementSnapshot item = FallbackRemeasurementSnapshots.newFallbackRemeasurementSnapshot("code-103", "title-796");
        try {
            item.moveTo(FallbackRemeasurementSnapshotStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackRemeasurementSnapshotStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        FallbackRemeasurementSnapshot item = FallbackRemeasurementSnapshots.newFallbackRemeasurementSnapshot("code-103", "title-796");
        item.setStatus(FallbackRemeasurementSnapshotStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackRemeasurementSnapshotStatus.IDLE), "move");
    }
}
