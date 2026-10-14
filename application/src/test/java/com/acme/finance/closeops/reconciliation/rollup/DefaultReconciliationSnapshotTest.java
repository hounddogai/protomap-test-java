package com.acme.finance.closeops.reconciliation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultReconciliationSnapshotTest {
    @Test
    void startsInCreated() {
        DefaultReconciliationSnapshot item = DefaultReconciliationSnapshots.newDefaultReconciliationSnapshot("code-852", "title-808");
        assertEquals(DefaultReconciliationSnapshotStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        DefaultReconciliationSnapshot item = DefaultReconciliationSnapshots.newDefaultReconciliationSnapshot("code-852", "title-808");
        try {
            item.moveTo(DefaultReconciliationSnapshotStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultReconciliationSnapshotStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        DefaultReconciliationSnapshot item = DefaultReconciliationSnapshots.newDefaultReconciliationSnapshot("code-852", "title-808");
        item.setStatus(DefaultReconciliationSnapshotStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultReconciliationSnapshotStatus.CREATED), "move");
    }
}
