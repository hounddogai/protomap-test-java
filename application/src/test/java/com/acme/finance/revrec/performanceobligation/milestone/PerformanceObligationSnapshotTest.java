package com.acme.finance.revrec.performanceobligation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationSnapshotTest {
    @Test
    void startsInDraft() {
        PerformanceObligationSnapshot item = PerformanceObligationSnapshots.newPerformanceObligationSnapshot("code-236", "title-495");
        assertEquals(PerformanceObligationSnapshotStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        PerformanceObligationSnapshot item = PerformanceObligationSnapshots.newPerformanceObligationSnapshot("code-236", "title-495");
        try {
            item.moveTo(PerformanceObligationSnapshotStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PerformanceObligationSnapshotStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PerformanceObligationSnapshot item = PerformanceObligationSnapshots.newPerformanceObligationSnapshot("code-236", "title-495");
        item.setStatus(PerformanceObligationSnapshotStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PerformanceObligationSnapshotStatus.DRAFT), "move");
    }
}
