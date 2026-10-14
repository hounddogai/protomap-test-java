package com.acme.finance.taxops.nexus.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualNexusRecordTest {
    @Test
    void startsInNew() {
        ManualNexusRecord item = ManualNexusRecords.newManualNexusRecord("code-953", "label-104");
        assertEquals(ManualNexusRecordStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        ManualNexusRecord item = ManualNexusRecords.newManualNexusRecord("code-953", "label-104");
        try {
            item.moveTo(ManualNexusRecordStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualNexusRecordStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ManualNexusRecord item = ManualNexusRecords.newManualNexusRecord("code-953", "label-104");
        item.setStatus(ManualNexusRecordStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualNexusRecordStatus.NEW), "move");
    }
}
