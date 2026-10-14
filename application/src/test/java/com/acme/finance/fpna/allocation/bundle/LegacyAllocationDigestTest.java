package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyAllocationDigestTest {
    @Test
    void startsInIdle() {
        LegacyAllocationDigest item = LegacyAllocationDigests.newLegacyAllocationDigest("code-893", "name-163");
        assertEquals(LegacyAllocationDigestStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        LegacyAllocationDigest item = LegacyAllocationDigests.newLegacyAllocationDigest("code-893", "name-163");
        try {
            item.moveTo(LegacyAllocationDigestStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyAllocationDigestStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        LegacyAllocationDigest item = LegacyAllocationDigests.newLegacyAllocationDigest("code-893", "name-163");
        item.setStatus(LegacyAllocationDigestStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyAllocationDigestStatus.IDLE), "move");
    }
}
