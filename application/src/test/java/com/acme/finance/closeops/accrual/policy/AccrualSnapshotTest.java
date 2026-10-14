package com.acme.finance.closeops.accrual.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualSnapshotTest {
    @Test
    void startsInCreated() {
        AccrualSnapshot item = AccrualSnapshots.newAccrualSnapshot("code-735", "label-96");
        assertEquals(AccrualSnapshotStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        AccrualSnapshot item = AccrualSnapshots.newAccrualSnapshot("code-735", "label-96");
        try {
            item.moveTo(AccrualSnapshotStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualSnapshotStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AccrualSnapshot item = AccrualSnapshots.newAccrualSnapshot("code-735", "label-96");
        item.setStatus(AccrualSnapshotStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualSnapshotStatus.CREATED), "move");
    }
}
