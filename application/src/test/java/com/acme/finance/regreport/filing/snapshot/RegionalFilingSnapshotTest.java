package com.acme.finance.regreport.filing.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalFilingSnapshotTest {
    @Test
    void startsInDraft() {
        RegionalFilingSnapshot item = RegionalFilingSnapshots.newRegionalFilingSnapshot("code-466", "label-901");
        assertEquals(RegionalFilingSnapshotStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        RegionalFilingSnapshot item = RegionalFilingSnapshots.newRegionalFilingSnapshot("code-466", "label-901");
        try {
            item.moveTo(RegionalFilingSnapshotStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalFilingSnapshotStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RegionalFilingSnapshot item = RegionalFilingSnapshots.newRegionalFilingSnapshot("code-466", "label-901");
        item.setStatus(RegionalFilingSnapshotStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalFilingSnapshotStatus.DRAFT), "move");
    }
}
