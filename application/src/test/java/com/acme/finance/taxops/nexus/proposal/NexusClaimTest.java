package com.acme.finance.taxops.nexus.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusClaimTest {
    @Test
    void startsInIdle() {
        NexusClaim item = NexusClaims.newNexusClaim("code-944", "label-920");
        assertEquals(NexusClaimStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        NexusClaim item = NexusClaims.newNexusClaim("code-944", "label-920");
        try {
            item.moveTo(NexusClaimStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NexusClaimStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        NexusClaim item = NexusClaims.newNexusClaim("code-944", "label-920");
        item.setStatus(NexusClaimStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NexusClaimStatus.IDLE), "move");
    }
}
