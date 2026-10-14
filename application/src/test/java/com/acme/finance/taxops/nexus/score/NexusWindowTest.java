package com.acme.finance.taxops.nexus.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusWindowTest {
    @Test
    void startsInRequested() {
        NexusWindow item = NexusWindows.newNexusWindow("code-395", "title-336");
        assertEquals(NexusWindowStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        NexusWindow item = NexusWindows.newNexusWindow("code-395", "title-336");
        try {
            item.moveTo(NexusWindowStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NexusWindowStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        NexusWindow item = NexusWindows.newNexusWindow("code-395", "title-336");
        item.setStatus(NexusWindowStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NexusWindowStatus.REQUESTED), "move");
    }
}
