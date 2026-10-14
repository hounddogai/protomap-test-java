package com.acme.finance.fpna.driver.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveDriverSnapshotTest {
    @Test
    void startsInDraft() {
        AdaptiveDriverSnapshot item = AdaptiveDriverSnapshots.newAdaptiveDriverSnapshot("code-298", "title-24");
        assertEquals(AdaptiveDriverSnapshotStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        AdaptiveDriverSnapshot item = AdaptiveDriverSnapshots.newAdaptiveDriverSnapshot("code-298", "title-24");
        try {
            item.moveTo(AdaptiveDriverSnapshotStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveDriverSnapshotStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        AdaptiveDriverSnapshot item = AdaptiveDriverSnapshots.newAdaptiveDriverSnapshot("code-298", "title-24");
        item.setStatus(AdaptiveDriverSnapshotStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveDriverSnapshotStatus.DRAFT), "move");
    }
}
