package com.acme.finance.taxops.nexus.nexusdigest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedNexusDigestTest {
    @Test
    void startsInPlanned() {
        WeightedNexusDigest item = WeightedNexusDigests.newWeightedNexusDigest("code-337", "name-182");
        assertEquals(WeightedNexusDigestStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        WeightedNexusDigest item = WeightedNexusDigests.newWeightedNexusDigest("code-337", "name-182");
        try {
            item.moveTo(WeightedNexusDigestStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedNexusDigestStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        WeightedNexusDigest item = WeightedNexusDigests.newWeightedNexusDigest("code-337", "name-182");
        item.setStatus(WeightedNexusDigestStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedNexusDigestStatus.PLANNED), "move");
    }
}
