package com.acme.finance.fpna.headcountplan.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackHeadcountPlanSnapshotTest {
    @Test
    void startsInPlanned() {
        FallbackHeadcountPlanSnapshot item = FallbackHeadcountPlanSnapshots.newFallbackHeadcountPlanSnapshot("code-243", "name-88");
        assertEquals(FallbackHeadcountPlanSnapshotStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        FallbackHeadcountPlanSnapshot item = FallbackHeadcountPlanSnapshots.newFallbackHeadcountPlanSnapshot("code-243", "name-88");
        try {
            item.moveTo(FallbackHeadcountPlanSnapshotStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackHeadcountPlanSnapshotStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        FallbackHeadcountPlanSnapshot item = FallbackHeadcountPlanSnapshots.newFallbackHeadcountPlanSnapshot("code-243", "name-88");
        item.setStatus(FallbackHeadcountPlanSnapshotStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackHeadcountPlanSnapshotStatus.PLANNED), "move");
    }
}
