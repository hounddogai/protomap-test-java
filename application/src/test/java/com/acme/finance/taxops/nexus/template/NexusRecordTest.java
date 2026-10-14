package com.acme.finance.taxops.nexus.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusRecordTest {
    @Test
    void startsInDraft() {
        NexusRecord item = NexusRecords.newNexusRecord("code-75", "name-225");
        assertEquals(NexusRecordStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        NexusRecord item = NexusRecords.newNexusRecord("code-75", "name-225");
        try {
            item.moveTo(NexusRecordStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NexusRecordStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        NexusRecord item = NexusRecords.newNexusRecord("code-75", "name-225");
        item.setStatus(NexusRecordStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NexusRecordStatus.DRAFT), "move");
    }
}
