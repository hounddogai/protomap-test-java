package com.acme.finance.investor.nav.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavSegmentTest {
    @Test
    void startsInIdle() {
        NavSegment item = NavSegments.newNavSegment("code-657", "title-579");
        assertEquals(NavSegmentStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        NavSegment item = NavSegments.newNavSegment("code-657", "title-579");
        try {
            item.moveTo(NavSegmentStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NavSegmentStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        NavSegment item = NavSegments.newNavSegment("code-657", "title-579");
        item.setStatus(NavSegmentStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NavSegmentStatus.IDLE), "move");
    }
}
