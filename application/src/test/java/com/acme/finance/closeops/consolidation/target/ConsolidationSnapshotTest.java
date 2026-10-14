package com.acme.finance.closeops.consolidation.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationSnapshotTest {
    @Test
    void startsInCreated() {
        ConsolidationSnapshot item = ConsolidationSnapshots.newConsolidationSnapshot("code-854", "label-992");
        assertEquals(ConsolidationSnapshotStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        ConsolidationSnapshot item = ConsolidationSnapshots.newConsolidationSnapshot("code-854", "label-992");
        try {
            item.moveTo(ConsolidationSnapshotStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ConsolidationSnapshotStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ConsolidationSnapshot item = ConsolidationSnapshots.newConsolidationSnapshot("code-854", "label-992");
        item.setStatus(ConsolidationSnapshotStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ConsolidationSnapshotStatus.CREATED), "move");
    }
}
