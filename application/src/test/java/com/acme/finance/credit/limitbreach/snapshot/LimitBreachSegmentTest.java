package com.acme.finance.credit.limitbreach.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachSegmentTest {
    @Test
    void startsInRequested() {
        LimitBreachSegment item = LimitBreachSegments.newLimitBreachSegment("code-955", "name-634");
        assertEquals(LimitBreachSegmentStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        LimitBreachSegment item = LimitBreachSegments.newLimitBreachSegment("code-955", "name-634");
        try {
            item.moveTo(LimitBreachSegmentStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LimitBreachSegmentStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LimitBreachSegment item = LimitBreachSegments.newLimitBreachSegment("code-955", "name-634");
        item.setStatus(LimitBreachSegmentStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LimitBreachSegmentStatus.REQUESTED), "move");
    }
}
