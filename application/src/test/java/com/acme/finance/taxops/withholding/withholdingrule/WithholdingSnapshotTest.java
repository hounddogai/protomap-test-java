package com.acme.finance.taxops.withholding.withholdingrule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingSnapshotTest {
    @Test
    void startsInCreated() {
        WithholdingSnapshot item = WithholdingSnapshots.newWithholdingSnapshot("code-167", "title-79");
        assertEquals(WithholdingSnapshotStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        WithholdingSnapshot item = WithholdingSnapshots.newWithholdingSnapshot("code-167", "title-79");
        try {
            item.moveTo(WithholdingSnapshotStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingSnapshotStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        WithholdingSnapshot item = WithholdingSnapshots.newWithholdingSnapshot("code-167", "title-79");
        item.setStatus(WithholdingSnapshotStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingSnapshotStatus.CREATED), "move");
    }
}
