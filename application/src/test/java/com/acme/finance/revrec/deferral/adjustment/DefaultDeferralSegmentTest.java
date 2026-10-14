package com.acme.finance.revrec.deferral.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultDeferralSegmentTest {
    @Test
    void startsInPlanned() {
        DefaultDeferralSegment item = DefaultDeferralSegments.newDefaultDeferralSegment("code-915", "title-261");
        assertEquals(DefaultDeferralSegmentStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        DefaultDeferralSegment item = DefaultDeferralSegments.newDefaultDeferralSegment("code-915", "title-261");
        try {
            item.moveTo(DefaultDeferralSegmentStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultDeferralSegmentStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        DefaultDeferralSegment item = DefaultDeferralSegments.newDefaultDeferralSegment("code-915", "title-261");
        item.setStatus(DefaultDeferralSegmentStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultDeferralSegmentStatus.PLANNED), "move");
    }
}
