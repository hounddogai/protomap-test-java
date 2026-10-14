package com.acme.finance.taxops.nexus.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusPlanTest {
    @Test
    void startsInRequested() {
        NexusPlan item = NexusPlans.newNexusPlan("code-356", "label-288");
        assertEquals(NexusPlanStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        NexusPlan item = NexusPlans.newNexusPlan("code-356", "label-288");
        try {
            item.moveTo(NexusPlanStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NexusPlanStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        NexusPlan item = NexusPlans.newNexusPlan("code-356", "label-288");
        item.setStatus(NexusPlanStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NexusPlanStatus.REQUESTED), "move");
    }
}
