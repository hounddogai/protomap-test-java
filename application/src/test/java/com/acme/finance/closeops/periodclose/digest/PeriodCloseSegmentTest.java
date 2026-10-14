package com.acme.finance.closeops.periodclose.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseSegmentTest {
    @Test
    void startsInOpen() {
        PeriodCloseSegment item = PeriodCloseSegments.newPeriodCloseSegment("code-217", "title-587");
        assertEquals(PeriodCloseSegmentStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        PeriodCloseSegment item = PeriodCloseSegments.newPeriodCloseSegment("code-217", "title-587");
        try {
            item.moveTo(PeriodCloseSegmentStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PeriodCloseSegmentStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PeriodCloseSegment item = PeriodCloseSegments.newPeriodCloseSegment("code-217", "title-587");
        item.setStatus(PeriodCloseSegmentStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PeriodCloseSegmentStatus.OPEN), "move");
    }
}
