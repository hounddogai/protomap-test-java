package com.acme.finance.taxops.nexus.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusRequestTest {
    @Test
    void startsInNew() {
        NexusRequest item = NexusRequests.newNexusRequest("code-927", "title-994");
        assertEquals(NexusRequestStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        NexusRequest item = NexusRequests.newNexusRequest("code-927", "title-994");
        try {
            item.moveTo(NexusRequestStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NexusRequestStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        NexusRequest item = NexusRequests.newNexusRequest("code-927", "title-994");
        item.setStatus(NexusRequestStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NexusRequestStatus.NEW), "move");
    }
}
