package com.acme.finance.investor.nav.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualNavRecordTest {
    @Test
    void startsInCreated() {
        ManualNavRecord item = ManualNavRecords.newManualNavRecord("code-712", "name-572");
        assertEquals(ManualNavRecordStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        ManualNavRecord item = ManualNavRecords.newManualNavRecord("code-712", "name-572");
        try {
            item.moveTo(ManualNavRecordStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualNavRecordStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ManualNavRecord item = ManualNavRecords.newManualNavRecord("code-712", "name-572");
        item.setStatus(ManualNavRecordStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualNavRecordStatus.CREATED), "move");
    }
}
