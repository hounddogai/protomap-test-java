package com.acme.finance.fpna.allocation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalAllocationSegmentTest {
    @Test
    void startsInPlanned() {
        RegionalAllocationSegment item = RegionalAllocationSegments.newRegionalAllocationSegment("code-49", "title-706");
        assertEquals(RegionalAllocationSegmentStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        RegionalAllocationSegment item = RegionalAllocationSegments.newRegionalAllocationSegment("code-49", "title-706");
        try {
            item.moveTo(RegionalAllocationSegmentStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalAllocationSegmentStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        RegionalAllocationSegment item = RegionalAllocationSegments.newRegionalAllocationSegment("code-49", "title-706");
        item.setStatus(RegionalAllocationSegmentStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalAllocationSegmentStatus.PLANNED), "move");
    }
}
