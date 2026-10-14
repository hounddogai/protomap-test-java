package com.acme.finance.taxops.nexus.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusSegmentTest {
    @Test
    void startsInCreated() {
        NexusSegment item = NexusSegments.newNexusSegment("code-340", "name-258");
        assertEquals(NexusSegmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        NexusSegment item = NexusSegments.newNexusSegment("code-340", "name-258");
        try {
            item.moveTo(NexusSegmentStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NexusSegmentStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        NexusSegment item = NexusSegments.newNexusSegment("code-340", "name-258");
        item.setStatus(NexusSegmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NexusSegmentStatus.CREATED), "move");
    }
}
