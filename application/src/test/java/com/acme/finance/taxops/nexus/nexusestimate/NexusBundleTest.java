package com.acme.finance.taxops.nexus.nexusestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusBundleTest {
    @Test
    void startsInNew() {
        NexusBundle item = NexusBundles.newNexusBundle("code-91", "title-330");
        assertEquals(NexusBundleStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        NexusBundle item = NexusBundles.newNexusBundle("code-91", "title-330");
        try {
            item.moveTo(NexusBundleStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NexusBundleStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        NexusBundle item = NexusBundles.newNexusBundle("code-91", "title-330");
        item.setStatus(NexusBundleStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NexusBundleStatus.NEW), "move");
    }
}
