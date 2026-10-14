package com.acme.finance.revrec.billing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalBillingSegmentTest {
    @Test
    void startsInPlanned() {
        RegionalBillingSegment item = RegionalBillingSegments.newRegionalBillingSegment("code-37", "title-924");
        assertEquals(RegionalBillingSegmentStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        RegionalBillingSegment item = RegionalBillingSegments.newRegionalBillingSegment("code-37", "title-924");
        try {
            item.moveTo(RegionalBillingSegmentStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalBillingSegmentStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        RegionalBillingSegment item = RegionalBillingSegments.newRegionalBillingSegment("code-37", "title-924");
        item.setStatus(RegionalBillingSegmentStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalBillingSegmentStatus.PLANNED), "move");
    }
}
