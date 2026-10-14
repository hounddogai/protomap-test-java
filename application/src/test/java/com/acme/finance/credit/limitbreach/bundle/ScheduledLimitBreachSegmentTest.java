package com.acme.finance.credit.limitbreach.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledLimitBreachSegmentTest {
    @Test
    void startsInDraft() {
        ScheduledLimitBreachSegment item = ScheduledLimitBreachSegments.newScheduledLimitBreachSegment("code-697", "name-868");
        assertEquals(ScheduledLimitBreachSegmentStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        ScheduledLimitBreachSegment item = ScheduledLimitBreachSegments.newScheduledLimitBreachSegment("code-697", "name-868");
        try {
            item.moveTo(ScheduledLimitBreachSegmentStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledLimitBreachSegmentStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ScheduledLimitBreachSegment item = ScheduledLimitBreachSegments.newScheduledLimitBreachSegment("code-697", "name-868");
        item.setStatus(ScheduledLimitBreachSegmentStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledLimitBreachSegmentStatus.DRAFT), "move");
    }
}
