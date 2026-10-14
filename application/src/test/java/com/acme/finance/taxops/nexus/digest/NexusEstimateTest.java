package com.acme.finance.taxops.nexus.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusEstimateTest {
    @Test
    void startsInRequested() {
        NexusEstimate item = NexusEstimates.newNexusEstimate("code-950", "label-700");
        assertEquals(NexusEstimateStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        NexusEstimate item = NexusEstimates.newNexusEstimate("code-950", "label-700");
        try {
            item.moveTo(NexusEstimateStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NexusEstimateStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        NexusEstimate item = NexusEstimates.newNexusEstimate("code-950", "label-700");
        item.setStatus(NexusEstimateStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NexusEstimateStatus.REQUESTED), "move");
    }
}
