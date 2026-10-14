package com.acme.finance.regreport.statutoryreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredStatutoryReturnSnapshotTest {
    @Test
    void startsInCreated() {
        TieredStatutoryReturnSnapshot item = TieredStatutoryReturnSnapshots.newTieredStatutoryReturnSnapshot("code-718", "title-187");
        assertEquals(TieredStatutoryReturnSnapshotStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        TieredStatutoryReturnSnapshot item = TieredStatutoryReturnSnapshots.newTieredStatutoryReturnSnapshot("code-718", "title-187");
        try {
            item.moveTo(TieredStatutoryReturnSnapshotStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredStatutoryReturnSnapshotStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        TieredStatutoryReturnSnapshot item = TieredStatutoryReturnSnapshots.newTieredStatutoryReturnSnapshot("code-718", "title-187");
        item.setStatus(TieredStatutoryReturnSnapshotStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredStatutoryReturnSnapshotStatus.CREATED), "move");
    }
}
