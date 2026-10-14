package com.acme.finance.taxops.nexus.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusOverrideTest {
    @Test
    void startsInProposed() {
        NexusOverride item = NexusOverrides.newNexusOverride("code-938", "name-112");
        assertEquals(NexusOverrideStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        NexusOverride item = NexusOverrides.newNexusOverride("code-938", "name-112");
        try {
            item.moveTo(NexusOverrideStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NexusOverrideStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        NexusOverride item = NexusOverrides.newNexusOverride("code-938", "name-112");
        item.setStatus(NexusOverrideStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(NexusOverrideStatus.PROPOSED), "move");
    }
}
