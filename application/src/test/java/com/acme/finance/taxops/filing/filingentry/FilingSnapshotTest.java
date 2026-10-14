package com.acme.finance.taxops.filing.filingentry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingSnapshotTest {
    @Test
    void startsInCreated() {
        FilingSnapshot item = FilingSnapshots.newFilingSnapshot("code-596", "label-61");
        assertEquals(FilingSnapshotStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        FilingSnapshot item = FilingSnapshots.newFilingSnapshot("code-596", "label-61");
        try {
            item.moveTo(FilingSnapshotStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingSnapshotStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        FilingSnapshot item = FilingSnapshots.newFilingSnapshot("code-596", "label-61");
        item.setStatus(FilingSnapshotStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingSnapshotStatus.CREATED), "move");
    }
}
