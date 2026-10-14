package com.acme.finance.investor.distribution.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionSegmentTest {
    @Test
    void startsInRequested() {
        DistributionSegment item = DistributionSegments.newDistributionSegment("code-195", "title-887");
        assertEquals(DistributionSegmentStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        DistributionSegment item = DistributionSegments.newDistributionSegment("code-195", "title-887");
        try {
            item.moveTo(DistributionSegmentStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DistributionSegmentStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        DistributionSegment item = DistributionSegments.newDistributionSegment("code-195", "title-887");
        item.setStatus(DistributionSegmentStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DistributionSegmentStatus.REQUESTED), "move");
    }
}
