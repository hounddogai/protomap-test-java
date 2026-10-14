package com.acme.finance.leasing.renewal.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalSegmentTest {
    @Test
    void startsInCreated() {
        RenewalSegment item = RenewalSegments.newRenewalSegment("code-381", "title-466");
        assertEquals(RenewalSegmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        RenewalSegment item = RenewalSegments.newRenewalSegment("code-381", "title-466");
        try {
            item.moveTo(RenewalSegmentStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RenewalSegmentStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RenewalSegment item = RenewalSegments.newRenewalSegment("code-381", "title-466");
        item.setStatus(RenewalSegmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RenewalSegmentStatus.CREATED), "move");
    }
}
