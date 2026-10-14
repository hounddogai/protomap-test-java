package com.acme.finance.cashmgmt.sweep.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalSweepSegmentTest {
    @Test
    void startsInPlanned() {
        RegionalSweepSegment item = RegionalSweepSegments.newRegionalSweepSegment("code-457", "name-398");
        assertEquals(RegionalSweepSegmentStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        RegionalSweepSegment item = RegionalSweepSegments.newRegionalSweepSegment("code-457", "name-398");
        try {
            item.moveTo(RegionalSweepSegmentStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalSweepSegmentStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        RegionalSweepSegment item = RegionalSweepSegments.newRegionalSweepSegment("code-457", "name-398");
        item.setStatus(RegionalSweepSegmentStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalSweepSegmentStatus.PLANNED), "move");
    }
}
