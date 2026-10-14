package com.acme.finance.taxops.nexus.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusBaselineTest {
    @Test
    void startsInIdle() {
        NexusBaseline item = NexusBaselines.newNexusBaseline("code-658", "title-901");
        assertEquals(NexusBaselineStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        NexusBaseline item = NexusBaselines.newNexusBaseline("code-658", "title-901");
        try {
            item.moveTo(NexusBaselineStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NexusBaselineStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        NexusBaseline item = NexusBaselines.newNexusBaseline("code-658", "title-901");
        item.setStatus(NexusBaselineStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NexusBaselineStatus.IDLE), "move");
    }
}
