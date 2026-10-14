package com.acme.finance.taxops.nexus.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusGroupTest {
    @Test
    void startsInRequested() {
        NexusGroup item = NexusGroups.newNexusGroup("code-461", "label-629");
        assertEquals(NexusGroupStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        NexusGroup item = NexusGroups.newNexusGroup("code-461", "label-629");
        try {
            item.moveTo(NexusGroupStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NexusGroupStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        NexusGroup item = NexusGroups.newNexusGroup("code-461", "label-629");
        item.setStatus(NexusGroupStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NexusGroupStatus.REQUESTED), "move");
    }
}
