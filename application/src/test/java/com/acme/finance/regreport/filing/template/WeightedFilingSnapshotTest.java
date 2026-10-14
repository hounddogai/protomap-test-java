package com.acme.finance.regreport.filing.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedFilingSnapshotTest {
    @Test
    void startsInNew() {
        WeightedFilingSnapshot item = WeightedFilingSnapshots.newWeightedFilingSnapshot("code-902", "title-727");
        assertEquals(WeightedFilingSnapshotStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        WeightedFilingSnapshot item = WeightedFilingSnapshots.newWeightedFilingSnapshot("code-902", "title-727");
        try {
            item.moveTo(WeightedFilingSnapshotStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedFilingSnapshotStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        WeightedFilingSnapshot item = WeightedFilingSnapshots.newWeightedFilingSnapshot("code-902", "title-727");
        item.setStatus(WeightedFilingSnapshotStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedFilingSnapshotStatus.NEW), "move");
    }
}
