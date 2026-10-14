package com.acme.finance.revrec.billing.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingSegmentTest {
    @Test
    void startsInNew() {
        BillingSegment item = BillingSegments.newBillingSegment("code-195", "name-52");
        assertEquals(BillingSegmentStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        BillingSegment item = BillingSegments.newBillingSegment("code-195", "name-52");
        try {
            item.moveTo(BillingSegmentStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BillingSegmentStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        BillingSegment item = BillingSegments.newBillingSegment("code-195", "name-52");
        item.setStatus(BillingSegmentStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BillingSegmentStatus.NEW), "move");
    }
}
